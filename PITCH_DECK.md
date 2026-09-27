# EduPulse: Doubt-to-Diagram
## Official Hackathon Pitch Deck & Slide-by-Slide Presentation Guide
*Target: 10-Slide Deck (Exportable to PDF & PPTX in 16:9 Widescreen)*

---

### Slide 1: Cover & Title
```
┌────────────────────────────────────────────────────────────────────────┐
│                                                                        │
│                              ⚡ EduPulse                               │
│                          DOUBT-TO-DIAGRAM                              │
│                                                                        │
│             100% Offline AI STEM Laboratory in Your Pocket             │
│                                                                        │
│   [ Camera OCR ] ──▶ [ CBSE 11/12 OKF ] ──▶ [ 60fps Vector Simulation ]│
│                                                                        │
│   Team Name: EduPulse Team                                             │
│   Target Silicon: Mobile GPU & NPU (Snapdragon / Dimensity / Tensor)   │
│   Track: Edge AI & Android On-Device Innovation                        │
│                                                                        │
└────────────────────────────────────────────────────────────────────────┘
```
- **Headline:** *EduPulse: Doubt-to-Diagram — 100% Offline AI STEM Laboratory in Your Pocket*
- **Sub-bullet:** Bridging the STEM abstraction gap by transforming handwritten student notebook doubts into grounded CBSE Class 11/12 reasoning, regional voice, and interactive 60 FPS vector physics simulations—purely on device silicon.
- **Presenter Note:** *"Judges, today students struggle with physics and mathematics far more than any other subject because of the cognitive abstraction gap. Furthermore, cloud AI tools demand internet, paid subscriptions, and output static walls of text. EduPulse is an edge-native STEM laboratory running 100% offline on smartphone silicon—grounded in CBSE Class 11 & 12 OKF knowledge and delivering interactive 60 FPS simulations where students physically manipulate variables."*

---

### Slide 2: The Core Problem: Why Students Fail STEM Subjects
- **1. The Cognitive Abstraction Gap (STEM vs. Other Subjects):**
  - In humanities and descriptive biology, concepts can be acquired through narrative prose, analogies, and verbal memorization.
  - In Physics and Mathematics, every formula ($F = ma$, $a = g(\sin\theta - \mu\cos\theta)$, $V = IR$, $T = 2\pi\sqrt{L/g}$) represents dynamic, multi-variable interactions in 3D space and time.
  - The human brain struggles to mentally simulate how changing an incline angle shrinks normal force or how doubling speed quadruples braking distance.
- **2. The Wall-of-Text Failure:**
  - Standard textbooks and AI chatbots (ChatGPT, Photomath) dump 40+ lines of static math equations.
  - Without visual-spatial feedback, students resort to rote formula memorization—and fail as soon as an exam alters boundary conditions. Over 70% of students abandon STEM problem solving out of frustration.
- **3. The Connectivity & Cost Divide:**
  - Over 60% of students in Tier-2/3 towns and rural schools have intermittent or zero broadband at home.
  - Cloud AI tutors require recurring $20/month fees and high-speed data, locking out millions of deserving students.

---

### Slide 3: The Pedagogical Paradigm Shift: Reading vs. Experiencing
- **Traditional Chatbots & Textbooks (Passive Memorization):**
  - **Static Equation Overload:** Students stare at dense derivations without developing physical intuition.
  - **Hidden Forces & Interactions:** Acceleration, normal vectors, friction opposing motion, and phase oscillations remain abstract math symbols.
  - **Fragile Knowledge:** Changing surface conditions or angles breaks the student's memorized template.
- **The EduPulse Breakthrough (Active Experimentation):**
  - **Doubt-to-Simulation:** Instantly synthesizes handwritten doubts into interactive 60 FPS Jetpack Compose Canvas models.
  - **Touch the Variables:** Students drag sliders for incline angle $\theta$, friction $\mu$, pendulum length $L$, gravity $g$, or circuit voltage $V$.
  - **Instant Cause & Effect:** Watch the normal force vector shrink in real time as an incline steepens; watch current surge as resistance drops.
  - **Deep Physical Intuition:** Converts intimidating symbolic formulas into tangible, experiential understanding.

---

### Slide 4: The Solution: 100% On-Device End-to-End Pipeline
- **100% Air-Gapped Silicon Flow:**
  1. **Capture / Input:** Photograph handwritten notes via CameraX or Android Photo Picker (zero cloud uploads).
  2. **PaddleOCR v5:** Local DBNet + CRNN via ONNX Runtime Mobile (~180ms) extracts skewed pencil handwriting.
  3. **CBSE Class 11 & 12 OKF Retrieval:** High-speed SQLite FTS5 engine matches canonical syllabus formulas in **< 1.5 ms**.
  4. **LiteRT-LM GPU Reasoning:** Quantized Gemma 2B running on OpenCL GPU (~25 tok/s), strictly grounded by OKF constraints to eliminate math hallucinations.
  5. **Deterministic Compose Canvas:** Automatically generates hardware-accelerated 60 FPS interactive physics simulations with live parameter sandboxes.

---

### Slide 5: Core Innovation 1: Dynamic Multi-Domain STEM Simulations
- **Real Multi-Domain Curriculum Coverage (Not Static WebViews):**
  - **Mechanics & Inclined Planes:** Resolves gravitational components ($mg\sin\theta, mg\cos\theta$), normal force ($N$), and kinetic friction ($f_k = \mu N$). Includes live angle sliders ($30^\circ - 60^\circ$) and surface presets (Ice, Wood, Rubber).
  - **Harmonic Oscillations & Pendulums:** Simple harmonic motion with real-time period $T = 2\pi\sqrt{L/g}$, Kinetic vs. Potential energy bar, and Earth vs. Moon gravity presets.
  - **Current Electricity & Ohm's Law:** DC circuit with animated ammeter deflection, switch toggle, battery voltage ($3\text{V} - 12\text{V}$), and load resistors ($V = IR$).
  - **Chemistry & Biology:** Bohr atomic electron shells ($2, 8, 18$), logarithmic pH scale ($0-14$), and Mendelian Punnett squares.
- **Simulation Stability Guarantee:**
  - Canvas parameters are immutable post-generation; the simulation never resets or drifts when the LLM finishes generating its solution.

---

### Slide 6: Core Innovation 2: Niche-Specific OKF for CBSE Class 11 & 12
- **Eliminating Hallucinations with Offline Structured Knowledge:**
  - **Curriculum Distillation:** 138 NCERT textbooks + 63 official JEE/NEET PYQs (660 MB raw PDFs) compressed into a **< 18 MB SQLite FTS5 database**.
  - **Micro-Footprint & Sub-2ms Latency:** Zero on-device embedding overhead; SQLite FTS5 retrieves exact formula nodes in **< 1.5 ms**.
  - **Strict Grounding:** Injects canonical CBSE Class 11 & 12 formulas, boundary conditions, and dimensional units directly into Gemma's prompt.
  - **Dual-Phase OCR Self-Healing:** Cross-references OKF canonical confusion tables to heal messy pencil handwriting (`isn` $\to$ `15N`, `mau` $\to$ `mass`, `skg` $\to$ `5 kg`).
  - **"Note-to-OKF" Personalization:** Students snap photos of coaching formula sheets (Allen, FIITJEE, Aakash) to compile their own private offline OKF cards.

---

### Slide 7: Core Innovation 3: Hyper-Local Vernacular & Offline Voice
- **Breaking the English STEM Language Barrier:**
  - Over 70% of state-board students study STEM in regional native languages.
  - EduPulse offers instant 1-tap switching between **English**, **తెలుగు (Telugu)**, and **हिन्दी (Hindi)**.
- **Zero Language Bleed-Through:**
  - Engineered prompt construction forces Gemma 2B to generate 100% native Devanagari and Telugu script without falling back to English.
- **Offline Text-to-Speech (TTS):**
  - Integrated with Android’s native offline TTS engine.
  - Automatically cleans Markdown syntax for natural auditory explanations.
  - Crucial accessibility for students with dyslexia or reading difficulties.

---

### Slide 8: Technical Architecture: The Edge-Silicon Stack
```mermaid
graph TD
    subgraph Input Layer
        A[CameraX Viewfinder] --> C[PaddleOCR v5 ONNX]
        B[User Chat / Doubt] --> C
    end

    subgraph Knowledge & Grounding
        C --> D[Dual-Phase OCR Healer]
        D --> E[CBSE 11/12 OKF Engine]
        E -->|SQLite FTS5 < 1.5ms| F[Canonical Formula Injection]
    end

    subgraph Edge AI Reasoning
        F --> G[LiteRT-LM OpenCL GPU Shader]
        G --> H[Quantized Gemma 2B INT4]
    end

    subgraph Simulation & Voice
        H --> I[Grounded Solution Stream]
        H --> J[Compose 60fps Vector Canvas]
        I --> K[Offline Android TTS]
        J --> L[Interactive What-If Sandboxes]
    end
```
- **Inference Runtime:** Native C++ LiteRT-LM with OpenCL GPU shaders.
- **Zero-Copy Memory Mapping:** 1.8 GB model weights mapped via OS `mmap`, keeping JVM heap under **10 MB**.
- **Vision & Knowledge:** PaddleOCR v5 ONNX Runtime Mobile (~180ms) + SQLite FTS5 (< 1.5ms).

---

### Slide 9: Live Hardware Telemetry & Zero-Cloud Proof
*Validated on Physical Silicon: iQOO Device (I2501) & Google Pixel 6a (Tensor G1)*

| Metric | EduPulse On-Device Performance | Cloud AI Baseline (ChatGPT / Photomath) |
|---|---|---|
| **Network Traffic** | **0.00 KB (100% Air-Gapped / Airplane Mode)** | ~500 KB – 2 MB per request |
| **Token Generation Speed** | **~22 – 28 tokens / sec (Mobile GPU)** | Network latency dependent (2.0 – 5.0s) |
| **OKF Knowledge Lookup** | **< 1.5 ms (SQLite FTS5)** | 500ms – 1.5s cloud vector search |
| **Vision OCR Latency** | **~160 – 240 ms (ONNX Runtime Mobile)** | 1.2 – 3.0s cloud roundtrip |
| **Active JVM Heap Memory** | **< 10 MB active (mmap zero-copy)** | N/A |
| **Subscription Cost** | **$0.00 / Lifetime Free** | $10 – $20 / month per student |
| **Student Privacy** | **100% Private (FERPA/COPPA Compliant)** | Handwriting & notes sent to cloud |

- **Built-in Silicon HUD:** Live in-app telemetry dashboard proves real-time GPU throughput and verified 0 KB network I/O directly to judges.

---

### Slide 10: Conclusion: Why EduPulse Wins the Hackathon
- **1. Real Pedagogical Breakthrough:**
  - Solves the core STEM Abstraction Gap by transforming passive text dumps into interactive 60 FPS simulations where students manipulate physical variables.
- **2. Niche-Specific CBSE Class 11 & 12 OKF:**
  - 203 NCERT textbooks and PYQs compressed into an offline < 18 MB SQLite knowledge base that eliminates LLM hallucinations and powers "Note-to-OKF" learning.
- **3. Genuine Edge Silicon Engineering:**
  - True on-device execution leveraging OpenCL GPU shaders, ONNX Runtime Mobile, zero-copy memory mapping, and zero cloud API dependencies.

> **Final Pitch Line:** *"EduPulse transforms any smartphone into an interactive, offline STEM laboratory — turning abstract formulas into physical intuition."*
