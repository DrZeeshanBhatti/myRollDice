# myRollDice

Developed by Dr. Zeeshan Bhatti

## Overview
`myRollDice` (package: `com.bsit.myrolldice`) is an Android Studio Java classroom example that lets users choose between 1 and 4 dice using a `RadioGroup` and roll them dynamically.

## Learning Objectives
- Handling selection changes with `RadioGroup.setOnCheckedChangeListener`.
- Generating random dice roll outcomes and updating `TextView` / `LinearLayout` results dynamically.
- Combining `RadioGroup`, `Button`, `TextView`, and `LinearLayout` widgets.

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, `ConstraintLayout`, `LinearLayout`, `RadioGroup`, `Button`, `TextView`
- **AndroidX Libraries:** `appcompat` (1.7.1), `activity` (1.10.1), `constraintlayout` (2.2.1)
- **Design:** Material Components (`com.google.android.material:material` 1.12.0)
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.1
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Features
- Dice count selector (`1 Dice`, `2 Dice`, `3 Dice`, `4 Dice`) via `RadioGroup` (`rgDiceCount`).
- `Roll Dice` button (`btnRoll`) displaying roll output in `tvMainResult` and `containerResults`.

## Project Structure
```text
myRollDice/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/bsit/myrolldice/MainActivity.java
│       └── res/layout/activity_main.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.1 (exact version Not specified in project files)
- **JDK:** Java 11
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `myRollDice` folder.
4. Wait for Gradle Sync to finish and run on an emulator or device (API 24+).

## Educational Purpose
This project is an educational example for teaching `RadioGroup` selection handling, randomness, and dynamic UI updates in Android.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
