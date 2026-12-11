# ⚡ EduPulse – Doubt to Diagram

**An Offline, On-Device AI Homework and Physics Problem Solver for Android**

Built for the **iQOO / Android On-Device AI Hackathon 2026**

---

## 🌟 Overview

**EduPulse** is an AI-powered educational application that helps students understand and solve physics problems directly on their Android devices, without requiring an internet connection.

It combines on-device Large Language Model (LLM) inference, Optical Character Recognition (OCR), interactive physics visualizations, and multilingual explanations to transform handwritten questions into step-by-step solutions and visual learning experiences.

Powered by **Google LiteRT-LM, Gemma 2B, PaddleOCR v5, and Jetpack Compose**, EduPulse delivers private, accessible, and interactive learning with zero cloud dependency.

📖 **Technical Documentation:** Refer to [`COMPLETE_PROJECT_DOCUMENTATION.md`](COMPLETE_PROJECT_DOCUMENTATION.md) for the complete technical blueprint, architecture, mathematical derivations, OCR correction techniques, and performance benchmarks.

---

## 🚀 Key Features

### 1. 📐 Doubt-to-Diagram – Interactive Physics Visualization
- Extracts physics parameters such as mass, velocity, acceleration, force, distance, and time from AI-generated solutions.
- Generates dynamic physics diagrams using Jetpack Compose Canvas.
- Includes:
  - **Motion Track View:** Visualizes velocity, braking force, stopping distance, and final resting position.
  - **Free-Body Diagram:** Represents normal force, gravity, motion, and retarding force.
  - **Motion Simulation:** Animates the movement of an object as it decelerates to rest.

### 2. 🧪 What-If Simulation Sandbox
- Allows students to experiment with different initial velocities using an interactive slider.
- Recalculates stopping distance and stopping time in real time.
- Uses the equations:

  \[
  s = \frac{u^2}{2a}, \qquad t = \frac{u}{a}
  \]

- Dynamically updates vector diagrams and physics parameters.
- Demonstrates concepts such as how doubling the initial velocity quadruples the stopping distance.

### 3. 📊 On-Device Silicon Telemetry
- Provides a live hardware and performance monitoring dashboard.
- Displays detected device hardware, inference backend, token generation speed, OCR latency, and JVM memory usage.
- Includes network traffic monitoring to demonstrate offline operation.

### 4. 🇮🇳 Multilingual AI Learning
- Supports English, Telugu, and Hindi.
- Generates explanations in native regional scripts.
- Uses language-specific system prompts to maintain consistent multilingual responses.

### 5. 🔊 Offline Voice Explanations
- Converts AI-generated explanations into speech using Android's native Text-to-Speech engine.
- Supports offline narration where compatible language voices are installed.
- Cleans Markdown formatting for a better listening experience.

### 6. 📸 Camera and Gallery-Based OCR
- Captures handwritten questions using CameraX.
- Supports image selection through Android Photo Picker.
- Extracts text using PaddleOCR v5.
- Applies rule-based text correction and AI-assisted reconstruction to improve OCR output.

---

## 🛠️ Technology Stack

| Component | Technology | Purpose |
|---|---|---|
| AI Inference | Google LiteRT-LM, Gemma 2B | On-device AI reasoning and solution generation |
| OCR | PaddleOCR v5, ONNX Runtime Mobile | Text detection and recognition |
| Android UI | Jetpack Compose, Material 3 | Modern native Android interface |
| Visualization | Compose Canvas | Interactive physics diagrams and animations |
| Camera | CameraX | Capturing handwritten questions |
| Audio | Android TextToSpeech | Offline spoken explanations |
| Language | Kotlin | Android application development |
| Security Analysis | Semgrep | Static security analysis |

---

## 📱 Hardware & Performance

**Test Device:** Google Pixel 6a – Google Tensor G1

Reported performance benchmarks:

| Metric | Performance |
|---|---|
| LLM Inference Speed | ~22–28 tokens/sec |
| OCR Processing Latency | ~180 ms |
| Active Java Heap | ~7 MB |
| Maximum Java Heap | 256 MB |
| Network Traffic | 0.00 KB during offline testing |
| Execution Mode | On-device inference |

*Performance figures are based on the reported physical-device testing environment and may vary across hardware configurations.*

---

## 🏗️ Project Architecture

```text
app/src/main/java/com/edupulse/app/
│
├── EduPulseApp.kt
├── MainActivity.kt
│
├── diagram/
│   ├── PhysicsDiagram.kt
│   └── DiagramRenderer.kt
│
├── llm/
│   └── GemmaEngine.kt
│
├── ocr/
│   ├── OcrCorrection.kt
│   └── paddle/
│       └── PaddleOCR pipeline
│
├── tts/
│   └── TtsManager.kt
│
└── ui/
    ├── HomeScreen.kt
    └── HomeViewModel.kt
```

### Architecture Components

- **LLM Engine:** Handles local Gemma inference through LiteRT-LM.
- **OCR Pipeline:** Detects and recognizes text from handwritten or printed questions.
- **Correction Layer:** Repairs common OCR errors using rule-based corrections and AI-assisted reconstruction.
- **Physics Engine:** Extracts relevant parameters and prepares structured physics data.
- **Diagram Renderer:** Generates interactive diagrams and animations.
- **TTS Manager:** Provides spoken explanations.
- **UI Layer:** Coordinates user interactions and application state through Jetpack Compose and StateFlow.

---

## 🧪 Testing & Validation

The project includes testing and validation across its major components.

**OCR Unit Tests**
```bash
uv run python ocr/test_ocr.py
```

**Security Analysis**
```bash
semgrep scan --config=p/security-audit
```

**Build Android Debug APK**
```bash
./gradlew assembleDebug
```

---

## 🔐 Privacy & Offline-First Design

EduPulse is designed around an offline-first architecture.

- AI inference runs locally on the device.
- OCR processing takes place on-device.
- No cloud API is required for the core solving workflow.
- Student questions and learning history can remain on the device.
- Offline functionality is validated through airplane-mode testing.

---

## 🎯 Project Vision

EduPulse aims to make quality STEM education more accessible by combining AI-powered problem solving with interactive visual learning.

Instead of simply providing answers, it helps students understand the underlying physics concepts through mathematical reasoning, visual demonstrations, simulations, and multilingual explanations.

**EduPulse – From Doubt to Discovery.**

