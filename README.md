# 🔒 Password Strength Analyzer & Security Tool

A robust, console-based Java application designed to evaluate the strength of user-entered passwords against industry-standard security baselines. This tool provides granular improvement feedback, generates high-entropy secure alternatives, and implements a secure database framework using cryptographic hashing to prevent historical password reuse.

## 🚀 Key Features

* **Multi-Criteria Strength Evaluation:** Employs advanced pattern matching to verify password length, casing rules (uppercase/lowercase distribution), numeric presence, and special character complexity.
* **Anti-Pattern Penalty Metrics:** Dynamically detects and penalizes common, easily guessable sequences (e.g., `123`, `password`) to protect against basic dictionary attacks.
* **Dynamic Password Generator:** Utilizes `SecureRandom` cryptographically strong number generation to offer tailor-made, secure alternatives that patch flaws in the user's initial input.
* **Historical Reuse Prevention (Database Simulation):** Leverages SHA-256 cryptographic hashing to store and intercept previously used passwords without storing plain text in memory or a database schema.

---

## 🛠️ Tech Stack & Concepts

* **Language:** Java (JDK 17+)
* **Architecture & Logic:** Regular Expressions (`java.util.regex`) for complexity constraints.
* **Cryptography:** SHA-256 Hashing (`java.security.MessageDigest`) ensuring secure data persistence practices.
* **IDE Tools Used:** Visual Studio Code (VS Code) / Spring Tool Suite (STS)

---

## 📂 File Architecture

```text
├── Main.java               # Core application runner and interactive terminal UI loop
├── PasswordAnalyzer.java   # Core evaluation logic, pattern tracking, and scoring systems
├── PasswordGenerator.java  # High-entropy random secure password generation algorithms
├── PasswordHistoryDB.java  # Simulated database tier using SHA-256 cryptographic hashes
└── README.md               # Project documentation
