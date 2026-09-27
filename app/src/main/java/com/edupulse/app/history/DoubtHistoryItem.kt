package com.edupulse.app.history

import com.edupulse.app.diagram.PhysicsDiagram
import org.json.JSONObject

data class DoubtHistoryItem(
    val id: String = java.util.UUID.randomUUID().toString(),
    val timestamp: Long = System.currentTimeMillis(),
    val title: String,
    val question: String,
    val solution: String,
    val diagram: PhysicsDiagram? = null,
    val languageCode: String = "ENGLISH",
    val subject: String = QuerySubject.GENERAL.name
) {
    val querySubject: QuerySubject
        get() = QuerySubject.fromName(subject)

    fun toJson(): JSONObject {
        val obj = JSONObject()
        obj.put("id", id)
        obj.put("timestamp", timestamp)
        obj.put("title", title)
        obj.put("question", question)
        obj.put("solution", solution)
        obj.put("languageCode", languageCode)
        obj.put("subject", subject)

        diagram?.let { d ->
            val diagObj = JSONObject()
            when (d) {
                is PhysicsDiagram.Kinematics -> {
                    diagObj.put("type", "kinematics")
                    diagObj.put("mass", d.mass)
                    diagObj.put("initialVelocity", d.initialVelocity)
                    diagObj.put("finalVelocity", d.finalVelocity)
                    diagObj.put("acceleration", d.acceleration)
                    diagObj.put("force", d.force)
                    diagObj.put("distance", d.distance)
                    diagObj.put("time", d.time)
                    diagObj.put("isDecelerating", d.isDecelerating)
                }
                is PhysicsDiagram.FreeBody -> {
                    diagObj.put("type", "freebody")
                    diagObj.put("mass", d.mass)
                    diagObj.put("normalForce", d.normalForce)
                    diagObj.put("gravityForce", d.gravityForce)
                    diagObj.put("appliedForce", d.appliedForce)
                    diagObj.put("frictionForce", d.frictionForce)
                    diagObj.put("netForce", d.netForce)
                }
                is PhysicsDiagram.Projectile -> {
                    diagObj.put("type", "projectile")
                    diagObj.put("angle", d.angle)
                    diagObj.put("velocity", d.velocity)
                    diagObj.put("range", d.range)
                    diagObj.put("maxHeight", d.maxHeight)
                    diagObj.put("timeOfFlight", d.timeOfFlight)
                }
                is PhysicsDiagram.Geometry -> {
                    diagObj.put("type", "geometry")
                    diagObj.put("shapeType", d.shapeType)
                    diagObj.put("title", d.title)
                    d.base?.let { diagObj.put("base", it.toDouble()) }
                    d.height?.let { diagObj.put("height", it.toDouble()) }
                    d.sideA?.let { diagObj.put("sideA", it.toDouble()) }
                    d.sideB?.let { diagObj.put("sideB", it.toDouble()) }
                    d.sideC?.let { diagObj.put("sideC", it.toDouble()) }
                    d.length?.let { diagObj.put("length", it.toDouble()) }
                    d.width?.let { diagObj.put("width", it.toDouble()) }
                    d.radius?.let { diagObj.put("radius", it.toDouble()) }
                    d.area?.let { diagObj.put("area", it.toDouble()) }
                    d.perimeter?.let { diagObj.put("perimeter", it.toDouble()) }
                    d.cost?.let { diagObj.put("cost", it.toDouble()) }
                    d.rate?.let { diagObj.put("rate", it.toDouble()) }
                    diagObj.put("unit", d.unit)
                    diagObj.put("subtype", d.subtype)
                    diagObj.put("description", d.description)
                }
                is PhysicsDiagram.Statistical -> {
                    diagObj.put("type", "statistical")
                    diagObj.put("title", d.title)
                    val arr = org.json.JSONArray()
                    d.dataPoints.forEach { arr.put(it.toDouble()) }
                    diagObj.put("dataPoints", arr)
                    diagObj.put("mean", d.mean.toDouble())
                    diagObj.put("median", d.median.toDouble())
                    diagObj.put("mode", d.mode.toDouble())
                    diagObj.put("minVal", d.minVal.toDouble())
                    diagObj.put("maxVal", d.maxVal.toDouble())
                }
                is PhysicsDiagram.CustomSimulation -> {
                    diagObj.put("type", "custom_simulation")
                    diagObj.put("htmlCode", d.htmlCode)
                    diagObj.put("title", d.title)
                }
                is PhysicsDiagram.InclinePlane -> {
                    diagObj.put("type", "incline_plane")
                    diagObj.put("angleDegrees", d.angleDegrees.toDouble())
                    diagObj.put("mass", d.mass.toDouble())
                    diagObj.put("frictionCoeff", d.frictionCoeff.toDouble())
                    diagObj.put("length", d.length.toDouble())
                    diagObj.put("acceleration", d.acceleration.toDouble())
                    diagObj.put("normalForce", d.normalForce.toDouble())
                    diagObj.put("gravityForce", d.gravityForce.toDouble())
                    diagObj.put("parallelForce", d.parallelForce.toDouble())
                    diagObj.put("frictionForce", d.frictionForce.toDouble())
                }
                is PhysicsDiagram.HarmonicPendulum -> {
                    diagObj.put("type", "pendulum")
                    diagObj.put("length", d.length.toDouble())
                    diagObj.put("gravity", d.gravity.toDouble())
                    diagObj.put("period", d.period.toDouble())
                    diagObj.put("frequency", d.frequency.toDouble())
                }
                is PhysicsDiagram.ElectricCircuit -> {
                    diagObj.put("type", "circuit")
                    diagObj.put("voltage", d.voltage.toDouble())
                    diagObj.put("resistance", d.resistance.toDouble())
                    diagObj.put("current", d.current.toDouble())
                    diagObj.put("power", d.power.toDouble())
                }
                is PhysicsDiagram.WaveMotion -> {
                    diagObj.put("type", "wave")
                    diagObj.put("waveSpeed", d.waveSpeed.toDouble())
                    diagObj.put("frequency", d.frequency.toDouble())
                    diagObj.put("wavelength", d.wavelength.toDouble())
                    diagObj.put("amplitude", d.amplitude.toDouble())
                }
                is PhysicsDiagram.ChemistryAtom -> {
                    diagObj.put("type", "atom")
                    diagObj.put("element", d.element)
                    diagObj.put("symbol", d.symbol)
                    diagObj.put("atomicNumber", d.atomicNumber)
                    diagObj.put("massNumber", d.massNumber)
                    diagObj.put("kShell", d.kShell)
                    diagObj.put("lShell", d.lShell)
                    diagObj.put("mShell", d.mShell)
                    diagObj.put("nShell", d.nShell)
                }
                is PhysicsDiagram.ChemistryPh -> {
                    diagObj.put("type", "ph")
                    diagObj.put("substance", d.substance)
                    diagObj.put("ph", d.ph.toDouble())
                }
                is PhysicsDiagram.BiologyGenetics -> {
                    diagObj.put("type", "genetics")
                    diagObj.put("trait", d.trait)
                    diagObj.put("p1", d.p1)
                    diagObj.put("p2", d.p2)
                    diagObj.put("dominantTrait", d.dominantTrait)
                    diagObj.put("recessiveTrait", d.recessiveTrait)
                }
                else -> {
                    diagObj.put("type", "other")
                }
            }
            obj.put("diagram", diagObj)
        }
        return obj
    }

    companion object {
        fun fromJson(obj: JSONObject): DoubtHistoryItem {
            val id = obj.optString("id", java.util.UUID.randomUUID().toString())
            val timestamp = obj.optLong("timestamp", System.currentTimeMillis())
            val title = obj.optString("title", "Physics Problem")
            val question = obj.optString("question", "")
            val solution = obj.optString("solution", "")
            val languageCode = obj.optString("languageCode", "ENGLISH")

            val diagram = if (obj.has("diagram")) {
                val d = obj.getJSONObject("diagram")
                when (d.optString("type")) {
                    "kinematics" -> PhysicsDiagram.Kinematics(
                        mass = d.optNullableString("mass"),
                        initialVelocity = d.optNullableString("initialVelocity"),
                        finalVelocity = d.optNullableString("finalVelocity"),
                        acceleration = d.optNullableString("acceleration"),
                        force = d.optNullableString("force"),
                        distance = d.optNullableString("distance"),
                        time = d.optNullableString("time"),
                        isDecelerating = d.optBoolean("isDecelerating", true)
                    )
                    "freebody" -> PhysicsDiagram.FreeBody(
                        mass = d.optNullableString("mass"),
                        normalForce = d.optNullableString("normalForce"),
                        gravityForce = d.optNullableString("gravityForce"),
                        appliedForce = d.optNullableString("appliedForce"),
                        frictionForce = d.optNullableString("frictionForce"),
                        netForce = d.optNullableString("netForce")
                    )
                    "projectile" -> PhysicsDiagram.Projectile(
                        angle = d.optNullableString("angle"),
                        velocity = d.optNullableString("velocity"),
                        range = d.optNullableString("range"),
                        maxHeight = d.optNullableString("maxHeight"),
                        timeOfFlight = d.optNullableString("timeOfFlight")
                    )
                    "geometry" -> PhysicsDiagram.Geometry(
                        shapeType = d.optString("shapeType", "TRIANGLE"),
                        title = d.optString("title", "Geometric Field"),
                        base = if (d.has("base")) d.getDouble("base").toFloat() else null,
                        height = if (d.has("height")) d.getDouble("height").toFloat() else null,
                        sideA = if (d.has("sideA")) d.getDouble("sideA").toFloat() else null,
                        sideB = if (d.has("sideB")) d.getDouble("sideB").toFloat() else null,
                        sideC = if (d.has("sideC")) d.getDouble("sideC").toFloat() else null,
                        length = if (d.has("length")) d.getDouble("length").toFloat() else null,
                        width = if (d.has("width")) d.getDouble("width").toFloat() else null,
                        radius = if (d.has("radius")) d.getDouble("radius").toFloat() else null,
                        area = if (d.has("area")) d.getDouble("area").toFloat() else null,
                        perimeter = if (d.has("perimeter")) d.getDouble("perimeter").toFloat() else null,
                        cost = if (d.has("cost")) d.getDouble("cost").toFloat() else null,
                        rate = if (d.has("rate")) d.getDouble("rate").toFloat() else null,
                        unit = d.optString("unit", "m"),
                        subtype = d.optString("subtype", "STANDARD"),
                        description = d.optString("description", "")
                    )
                    "statistical" -> {
                        val arr = d.optJSONArray("dataPoints")
                        val pts = mutableListOf<Float>()
                        if (arr != null) {
                            for (k in 0 until arr.length()) {
                                pts.add(arr.getDouble(k).toFloat())
                            }
                        }
                        val mean = d.optDouble("mean", 0.0).toFloat()
                        val median = d.optDouble("median", 0.0).toFloat()
                        val mode = d.optDouble("mode", 0.0).toFloat()
                        val minVal = d.optDouble("minVal", 0.0).toFloat()
                        val maxVal = d.optDouble("maxVal", 0.0).toFloat()
                        PhysicsDiagram.Statistical(
                            title = d.optString("title", "Statistics: Mean, Median & Mode"),
                            dataPoints = pts,
                            mean = mean,
                            median = median,
                            mode = mode,
                            minVal = minVal,
                            maxVal = maxVal,
                            frequencyMap = pts.groupingBy { it }.eachCount()
                        )
                    }
                    "custom_simulation" -> PhysicsDiagram.CustomSimulation(
                        htmlCode = d.optString("htmlCode", ""),
                        title = d.optString("title", "Interactive Simulation")
                    )
                    "incline_plane" -> PhysicsDiagram.InclinePlane(
                        angleDegrees = d.optDouble("angleDegrees", 30.0).toFloat(),
                        mass = d.optDouble("mass", 5.0).toFloat(),
                        frictionCoeff = d.optDouble("frictionCoeff", 0.2).toFloat(),
                        length = d.optDouble("length", 10.0).toFloat(),
                        acceleration = d.optDouble("acceleration", 3.24).toFloat(),
                        normalForce = d.optDouble("normalForce", 42.4).toFloat(),
                        gravityForce = d.optDouble("gravityForce", 49.0).toFloat(),
                        parallelForce = d.optDouble("parallelForce", 24.5).toFloat(),
                        frictionForce = d.optDouble("frictionForce", 8.5).toFloat()
                    )
                    "pendulum" -> PhysicsDiagram.HarmonicPendulum(
                        length = d.optDouble("length", 1.0).toFloat(),
                        gravity = d.optDouble("gravity", 9.8).toFloat(),
                        period = d.optDouble("period", 2.0).toFloat(),
                        frequency = d.optDouble("frequency", 0.5).toFloat()
                    )
                    "circuit" -> PhysicsDiagram.ElectricCircuit(
                        voltage = d.optDouble("voltage", 12.0).toFloat(),
                        resistance = d.optDouble("resistance", 4.0).toFloat(),
                        current = d.optDouble("current", 3.0).toFloat(),
                        power = d.optDouble("power", 36.0).toFloat()
                    )
                    "wave" -> PhysicsDiagram.WaveMotion(
                        waveSpeed = d.optDouble("waveSpeed", 340.0).toFloat(),
                        frequency = d.optDouble("frequency", 170.0).toFloat(),
                        wavelength = d.optDouble("wavelength", 2.0).toFloat(),
                        amplitude = d.optDouble("amplitude", 1.0).toFloat()
                    )
                    "atom" -> PhysicsDiagram.ChemistryAtom(
                        element = d.optString("element", "Hydrogen"),
                        symbol = d.optString("symbol", "H"),
                        atomicNumber = d.optInt("atomicNumber", 1),
                        massNumber = d.optInt("massNumber", 1),
                        kShell = d.optInt("kShell", 1),
                        lShell = d.optInt("lShell", 0),
                        mShell = d.optInt("mShell", 0),
                        nShell = d.optInt("nShell", 0)
                    )
                    "ph" -> PhysicsDiagram.ChemistryPh(
                        substance = d.optString("substance", "Pure Water"),
                        ph = d.optDouble("ph", 7.0).toFloat()
                    )
                    "genetics" -> PhysicsDiagram.BiologyGenetics(
                        trait = d.optString("trait", "Plant Height"),
                        p1 = d.optString("p1", "Bb"),
                        p2 = d.optString("p2", "Bb"),
                        dominantTrait = d.optString("dominantTrait", "Dominant"),
                        recessiveTrait = d.optString("recessiveTrait", "Recessive")
                    )
                    else -> null
                }
            } else null

            val subject = if (obj.has("subject")) {
                obj.optString("subject", QuerySubject.GENERAL.name)
            } else {
                QueryClassifier.classify(question, diagram).name
            }

            return DoubtHistoryItem(
                id = id,
                timestamp = timestamp,
                title = title,
                question = question,
                solution = solution,
                diagram = diagram,
                languageCode = languageCode,
                subject = subject
            )
        }

        private fun JSONObject.optNullableString(key: String): String? {
            return if (has(key) && !isNull(key)) optString(key).takeIf { it.isNotBlank() } else null
        }
    }
}
