# 🚨 Smart Emergency Monitoring Android App

## 📌 Overview

This project is an Android-based application designed to enhance safety by monitoring potential emergency situations such as accidents. It uses mobile sensors and stored user data to assist in rapid emergency response.

The app allows users to store emergency contacts, medical information, and vehicle details, which can be accessed or used during critical situations.

---

## ✨ Features

* 📱 **Sensor-Based Monitoring**

  * Detects abnormal movements using device sensors (via `SensorService`)

* 📞 **Emergency Contact Management**

  * Add, view, and delete emergency contacts
  * Store multiple contacts for alerts

* 🏥 **Medical Details Storage**

  * Save important health information (e.g., blood group, conditions)

* 🚗 **Vehicle Information Management**

  * Store vehicle-related details for identification during emergencies

* 🧭 **User-Friendly Navigation**

  * Menu-driven interface for easy access to features

---

## 🛠️ Tech Stack

* **Language:** Java
* **Platform:** Android
* **IDE:** Android Studio
* **Build System:** Gradle
* **Components Used:**

  * Android Activities
  * Services (SensorService)
  * Local Data Handling
  * UI Layouts (XML)

---

## 📂 Project Structure

```
MyApplication2/
│
├── app/
│   ├── src/main/java/com/example/myapplication/
│   │   ├── MainActivity.java
│   │   ├── menuactivity.java
│   │   ├── SensorService.java
│   │   ├── ContactsManager.java
│   │   ├── Contact.java
│   │   ├── AddContactActivity.java
│   │   ├── ViewContactsActivity.java
│   │   ├── DeleteContactsActivity.java
│   │   ├── MedicalDetailsActivity.java
│   │   ├── VehicleDetailsActivity.java
│   │   ├── VehicleInfoActivity.java
│   │   └── ...
│   │
│   └── res/ (UI layouts, resources)
│
├── build.gradle.kts
├── settings.gradle.kts
└── gradle/
```

---

## ⚙️ Installation & Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/your-username/your-repo-name.git
   ```

2. Open in **Android Studio**

3. Sync Gradle files

4. Connect an Android device or emulator

5. Run the application ▶️

---

## ▶️ Usage

1. Launch the app
2. Navigate through the menu
3. Add emergency contacts
4. Enter medical and vehicle details
5. Keep the app running to enable sensor-based monitoring

---

## 📸 Screenshots

*(Add screenshots here)*

* Home Screen
* Contact Management
* Medical Details Page
* Sensor Detection UI

---

## 🔮 Future Enhancements

* 📍 GPS-based location tracking during emergencies
* 📡 Automatic SMS/Call alerts to emergency contacts
* ☁️ Cloud database integration (Firebase)
* 🤖 AI-based accident detection improvement
* 🔔 Real-time notifications

---

## 👨‍💻 Author

**Narendra**

* 🎓 CSE - AIML Student
* 🏫 Kalasalingam Academy of Research and Education
* 🔗 GitHub: https://github.com/gowllanarendra

---

## 📄 License

This project is for educational purposes. You can modify and use it as needed.

---

## 💡 Summary

This project demonstrates:

* Android app development
* Sensor integration
* Real-world problem solving (emergency response)
* Data management within mobile apps

---
