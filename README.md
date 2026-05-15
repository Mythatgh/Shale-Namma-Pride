# 📚 Shale-Namma Pride

<div align="center">

![Android](https://img.shields.io/badge/Platform-Android-green?style=for-the-badge)
![Kotlin](https://img.shields.io/badge/Kotlin-1.9-blue?style=for-the-badge&logo=kotlin)
![Firebase](https://img.shields.io/badge/Firebase-Realtime_Database-orange?style=for-the-badge&logo=firebase)
![Architecture](https://img.shields.io/badge/Architecture-MVVM-purple?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Active-success?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-red?style=for-the-badge)

### Android Application for Government School Transparency & Community Engagement

</div>

---

# 📖 Overview

**Shale-Namma Pride** is an Android application designed to strengthen transparency and communication between government schools and parents through digital engagement.

The platform enables schools to showcase:
- Daily mid-day meal updates
- School infrastructure and facilities
- Student achievements and activities
- Parent feedback and communication

The project focuses on improving public trust in government schools while promoting digital governance and community participation.

---

# 🎯 Problem Statement

Many government schools have significantly improved infrastructure and educational quality. However, parents in rural and semi-urban areas are often unaware of these developments, resulting in preference toward private institutions.

This project addresses:
- Lack of school transparency
- Weak parent-school communication
- Limited visibility of school activities
- Low community participation

---

# ✨ Key Features

## 🥗 Daily Meal Updates
- Upload daily mid-day meal information
- Display meal details to parents
- Firebase-based real-time updates

## 🏫 School Facility Showcase
- Display school infrastructure
- Gallery for classrooms, labs, and libraries
- Community transparency portal

## 🏆 Student Achievement Portal
- Showcase academic toppers
- Sports and extracurricular achievements
- Recognition of student excellence

## 📝 Parent Feedback System
- Feedback and suggestions from parents
- Anonymous feedback option
- Community interaction support

## 🌐 Multilingual Support
- Kannada and English support
- Accessible educational communication

---

# 🛠 Tech Stack

| Category | Technology |
|---|---|
| Language | Kotlin |
| Backend | Firebase Realtime Database |
| Authentication | Firebase Authentication |
| Storage | Firebase Storage |
| Architecture | MVVM |
| UI Framework | Material Design 3 |
| Version Control | Git & GitHub |
| CI/CD | GitHub Actions |
| IDE | Android Studio |

---

# 🏗 System Architecture

```text
┌────────────────────┐
│      UI Layer      │
│ Activities/Layouts │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│    ViewModel       │
│ Business Logic     │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│    Repository      │
│ Data Management    │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Firebase Services  │
│ Auth / DB / Store  │
└────────────────────┘
```

---

# 📂 Repository Structure

```text
Shale-Namma-Pride/
│
├── app/
│   ├── src/main/
│   │   ├── java/com/shalenammapride/
│   │   ├── res/layout/
│   │   └── AndroidManifest.xml
│
├── .github/
│   └── workflows/
│
├── docs/
│   ├── architecture/
│   ├── screenshots/
│   └── diagrams/
│
├── README.md
├── LICENSE
├── build.gradle
├── settings.gradle
└── .gitignore
```

---

# 📱 Application Modules

| Module | Description |
|---|---|
| Dashboard | Main navigation interface |
| Meal Updates | Daily meal information |
| Feedback System | Parent communication |
| Student Stars | Achievement display |
| Gallery | Facility showcase |
| Firebase Backend | Data synchronization |

---

# 🔥 Firebase Integration

The application uses Firebase services for:
- Realtime Database
- Authentication
- Cloud Storage
- Push Notifications

---

# ⚙️ Installation Guide

## 1️⃣ Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/Shale-Namma-Pride.git
```

---

## 2️⃣ Open in Android Studio

Open the project directory using Android Studio.

---

## 3️⃣ Add Firebase Configuration

Place:

```text
google-services.json
```

inside:

```text
app/
```

---

## 4️⃣ Sync Gradle

Allow Gradle dependencies to download.

---

## 5️⃣ Run Application

Run the application using:
- Android Emulator
- Physical Android Device

---

# 📸 Screenshots

## 🏠 Home Screen
(Add Screenshot)

---

## 🥗 Meal Update Module
(Add Screenshot)

---

## 📝 Feedback Module
(Add Screenshot)

---

# 🧪 Testing

The project includes:
- Functional Testing
- UI Testing
- Firebase Connectivity Testing
- Input Validation Testing

---

# 🔐 Security Features

- Firebase Authentication
- Secure database access
- Input validation
- Anonymous feedback handling

---

# 🚀 Future Enhancements

- AI-powered school assistant chatbot
- Attendance management
- Voice-based Kannada support
- Push notifications
- School analytics dashboard
- Event live streaming
- AI-based feedback summarization

---

# 📊 Project Objectives

- Improve public school transparency
- Encourage parent participation
- Digitize educational communication
- Strengthen community trust
- Promote digital governance

---

# 🎓 Academic Relevance

This project demonstrates:
- Android Application Development
- Firebase Backend Integration
- MVVM Architecture Implementation
- Real-time Database Management
- UI/UX Design Principles
- GitHub Repository Management

---

# 👨‍💻 Contributor

### Mythili Anil

Bachelor of Engineering – Artificial Intelligence & Machine Learning

---

# 📄 License

This project is licensed under the MIT License.

---

# ⭐ Acknowledgements

- Firebase Documentation
- Android Developer Documentation
- Material Design Guidelines
- Open Source Android Community

---

<div align="center">

### 🌟 If you found this project useful, consider giving it a star on GitHub!

</div>
