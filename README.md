FingerPaint Digit Recognition App
Android App • Kotlin • MNIST Machine Learning Model • IS 413 Final Project

This project is an Android application that allows users to draw handwritten digits directly on the screen using a custom FingerPaintView. The drawing is then processed and fed into a TensorFlow Lite MNIST model, which predicts the digit and displays both the classification result and the model’s probability scores.

This project was built as the IS 413 Final Project, with collaboration from Jade.

Features
🎨 FingerPaint Drawing Canvas

Custom Kotlin class: FingerPaintView

Supports finger-based freehand drawing

Adjustable brush stroke width, height, color

Styled using XML attributes

Black canvas / white stroke by default (optimized for MNIST)

🧠 Machine Learning (MNIST)

Integrated TensorFlow Lite MNIST model

Converts the bitmap from the drawing canvas to a 28×28 grayscale image

Predicts the drawn number

Displays:

Top prediction (0–9)

Confidence probability

Optional full probability vector for each digit

🖥️ UI (MainActivity + XML Layout)

Canvas for drawing

"Predict" button

"Clear" button

Text area showing prediction results

FingerPaint customization options available in XML

📂 Project Structure
app/
 ├── java/.../MainActivity.kt
 ├── java/.../FingerPaintView.kt
 ├── assets/mnist_model.tflite
 ├── res/layout/activity_main.xml
 └── res/values/attrs.xml   (custom FingerPaint attributes)

 How It Works

User draws a digit on the FingerPaintView.

The app captures the drawing as a bitmap.

Bitmap is resized and normalized to 28×28 grayscale.

Sent to the TFLite MNIST model.

The result is shown in the UI.



🛠️ Setup
1. Clone the project
git clone https://github.com/your-username/fingerpaint-mnist-app.git

2. Open in Android Studio

Android Studio Hedgehog or newer recommended

Uses Kotlin + XML-based layouts

3. Add the MNIST Model

Place your TensorFlow Lite model in:

app/src/main/assets/mnist.tflite

4. Build & Run

Connect an Android device or use Emulator

Tap "Draw", write a number

Tap Predict

See the result instantly!
