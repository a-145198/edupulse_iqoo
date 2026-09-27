package com.edupulse.app.knowledge

import android.content.Context
import android.util.Log
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader

data class FormulaRecord(
    val id: String,
    val subject: String,
    val examRelevance: List<String>,
    val topic: String,
    val formulas: Map<String, List<String>>,
    val keyConcepts: List<String>
)

/**
 * In-memory repository for verified JEE/NEET/CBSE formulas loaded from formulas.json.
 * Acts alongside OkfRepository to ground LLM reasoning in verified syllabus formulas.
 */
object FormulaRepository {
    private const val TAG = "FormulaRepository"
    private const val FILE_NAME = "formulas.json"

    private var records: List<FormulaRecord>? = null

    @Synchronized
    fun initialize(context: Context) {
        if (records != null) return
        try {
            val list = mutableListOf<FormulaRecord>()
            context.assets.open(FILE_NAME).use { inputStream ->
                BufferedReader(InputStreamReader(inputStream)).useLines { lines ->
                    for (line in lines) {
                        val trimmed = line.trim()
                        if (trimmed.isEmpty() || !trimmed.startsWith("{")) continue
                        try {
                            val obj = JSONObject(trimmed)
                            val id = obj.optString("id", "")
                            val subject = obj.optString("subject", "")
                            val topic = obj.optString("topic", "")

                            val examRel = mutableListOf<String>()
                            val examArr = obj.optJSONArray("exam_relevance")
                            if (examArr != null) {
                                for (i in 0 until examArr.length()) examRel.add(examArr.getString(i))
                            }

                            val formulasMap = mutableMapOf<String, List<String>>()
                            val formsObj = obj.optJSONObject("formulas")
                            if (formsObj != null) {
                                val keys = formsObj.keys()
                                while (keys.hasNext()) {
                                    val k = keys.next()
                                    val fArr = formsObj.optJSONArray(k)
                                    val fList = mutableListOf<String>()
                                    if (fArr != null) {
                                        for (j in 0 until fArr.length()) fList.add(fArr.getString(j))
                                    }
                                    formulasMap[k] = fList
                                }
                            }

                            val keyConcepts = mutableListOf<String>()
                            val conceptsArr = obj.optJSONArray("key_concepts")
                            if (conceptsArr != null) {
                                for (i in 0 until conceptsArr.length()) keyConcepts.add(conceptsArr.getString(i))
                            }

                            list.add(
                                FormulaRecord(
                                    id = id,
                                    subject = subject,
                                    examRelevance = examRel,
                                    topic = topic,
                                    formulas = formulasMap,
                                    keyConcepts = keyConcepts
                                )
                            )
                        } catch (e: Exception) {
                            Log.w(TAG, "Error parsing formula line: ${e.message}")
                        }
                    }
                }
            }
            records = list
            Log.i(TAG, "Loaded ${list.size} verified formula topics from $FILE_NAME")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load $FILE_NAME: ${e.message}", e)
        }
    }

    private val STOP_WORDS = setOf(
        "what", "is", "the", "a", "an", "and", "or", "in", "on", "at", "to", "for",
        "of", "with", "by", "from", "how", "why", "which", "where", "when", "who",
        "does", "do", "did", "can", "could", "will", "would", "should", "shall",
        "that", "this", "these", "those", "are", "were", "was", "been", "being",
        "have", "has", "had", "find", "calculate", "state", "explain", "give", "define"
    )

    fun findMatchingFormula(context: Context, queryText: String): FormulaRecord? {
        initialize(context)
        val allRecords = records ?: return null

        val tokens = queryText.lowercase()
            .split(Regex("[^\\p{L}\\p{N}]+"))
            .filter { it.length > 2 && it !in STOP_WORDS }
            .distinct()

        if (tokens.isEmpty()) return null

        var bestRecord: FormulaRecord? = null
        var bestScore = 0

        for (rec in allRecords) {
            var score = 0
            val topicLower = rec.topic.lowercase()
            val subjectLower = rec.subject.lowercase()

            for (token in tokens) {
                if (topicLower.contains(token)) score += 6
                if (subjectLower.contains(token)) score += 2

                // Check formulas and concepts
                for ((subcat, fList) in rec.formulas) {
                    if (subcat.lowercase().contains(token)) score += 4
                    for (f in fList) {
                        if (f.lowercase().contains(token)) score += 2
                    }
                }
                for (c in rec.keyConcepts) {
                    if (c.lowercase().contains(token)) score += 1
                }
            }

            if (score > bestScore && score >= 5) {
                bestScore = score
                bestRecord = rec
            }
        }

        if (bestRecord != null) {
            Log.i(TAG, "Matched formula record: ${bestRecord.id} (${bestRecord.topic}) with score $bestScore")
        }
        return bestRecord
    }

    fun getGroundingPrompt(context: Context, queryText: String): String? {
        val record = findMatchingFormula(context, queryText) ?: return null

        val sb = StringBuilder()
        sb.append("\n[VERIFIED FORMULA GROUNDING - JEE/NEET/CBSE]\n")
        sb.append("Topic: ${record.topic} (${record.subject} - ${record.examRelevance.joinToString(", ")})\n")
        sb.append("Verified Formulas to strictly apply:\n")
        for ((cat, fList) in record.formulas) {
            sb.append("• ${cat.replace('_', ' ').replaceFirstChar { it.uppercase() }}:\n")
            for (f in fList.take(6)) {
                sb.append("  - $f\n")
            }
        }
        if (record.keyConcepts.isNotEmpty()) {
            sb.append("Core Concepts:\n")
            for (c in record.keyConcepts.take(3)) {
                sb.append("  - $c\n")
            }
        }
        sb.append("[/VERIFIED FORMULA GROUNDING]\n")
        return sb.toString()
    }
}
