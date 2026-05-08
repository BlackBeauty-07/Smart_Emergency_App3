# UKZN Westville Smart Emergency Response System

## Mobile Cloud Implementation Project

### Developer Information
- **Platform:** Native Android Application  
- **Development Language:** Kotlin  
- **UI Framework:** Jetpack Compose  

---

# Introduction

The **UKZN Westville Smart Emergency Response System** is a mobile application designed to improve campus safety by allowing students and staff to report, track, and manage emergency incidents in real time.

The application was developed specifically for the **UKZN Westville Campus** and addresses the problem of delayed emergency reporting by providing a fast, intelligent, and user-friendly digital reporting system.

The system includes:
- AI-powered emergency severity classification
- Real-time incident tracking
- Community verification features
- Voice recognition reporting
- Weather alert integration
- Secure user authentication

---

# System Architecture

The application follows the **MVVM (Model-View-ViewModel)** architecture pattern.

## Architecture Layers

### Model Layer
Handles:
- Incident data
- User information
- Notifications
- Persistent storage

### ViewModel Layer
Responsible for:
- Business logic
- State management
- Data processing
- AI severity classification

### View Layer
Built entirely using:
- Jetpack Compose
- Material Design 3

---

# Technology Stack

| Technology | Purpose |
|---|---|
| **Kotlin** | Primary programming language |
| **Jetpack Compose** | Modern declarative UI |
| **MVVM Architecture** | Clean code structure |
| **SharedPreferences** | Local persistent storage |
| **Kotlinx Serialization** | JSON serialization |
| **Retrofit + OkHttp** | API networking |
| **SpeechRecognizer API** | Voice recognition |
| **NotificationManager** | Push notifications |
| **Coil** | Image loading |
| **Material Design 3** | Professional UI components |

---

# Data Persistence

The application uses **SharedPreferences** with **JSON serialization** to permanently store data on the device.

## Stored Data
- User credentials
- Incident reports
- Vote tracking
- Session management
- App settings

## Image Storage
Incident images are stored permanently using:
- Internal app file storage
- Custom `ImageHelper` utility

All data survives:
- App restarts
- Device restarts

---

# Networking & API Integration

The application integrates networking functionality using:

- **Retrofit**
- **OkHttp**
- **REST API communication**

## Features
- Automatic weather alerts
- Dangerous condition monitoring
- Thunderstorm notifications
- Heavy rain warnings
- Network logging interceptor

---

# Communication Ranges

The system supports all required networking ranges:

| Range | Technology |
|---|---|
| **Short Range** | WiFi & Bluetooth |
| **Medium Range** | 4G / 5G Cellular |
| **Long Range** | Internet / Cloud Communication |

---

# Security & Authentication

## Authentication Features
- User registration
- Secure login system
- Session persistence
- Logout functionality

## User Credentials
Users register using:
- Full name
- Student number
- Email address
- Password

## Security Measures
- Input validation
- Permission-based access
- Session tracking
- Vote fraud prevention
- JWT-ready architecture for future upgrades

---

# AI & Emerging Technologies

## AI Severity Classification

The application automatically classifies incidents based on keywords detected in the title and description.

### Severity Levels

| Severity | Example Keywords |
|---|---|
| **Critical** | Fire, gun, bomb, attack |
| **Moderate** | Injury, theft, assault |
| **Low** | General incidents |

Classification happens in real time while the user types.

---

## SafetyAI Chatbot

An intelligent campus safety chatbot that assists users with:
- Emergency procedures
- Safety guidance
- Contact information
- Campus support information

### Supported Emergencies
- Fire emergencies
- Medical emergencies
- Assaults
- Robberies
- Bomb threats

---

## Voice Recognition

Using Android's native `SpeechRecognizer API`, users can:
- Speak emergency reports
- Convert speech to text
- Auto-fill report forms
- Trigger AI severity classification

Configured for:
- South African English

---

# CRUD Operations

The system fully supports CRUD functionality.

## Create
Students can report emergencies with:
- Title
- Description
- Location
- Severity
- Photo evidence

---

## Read
Users can:
- View all incidents
- Search incidents
- Filter incidents by category

---

## Update
Users can:
- Edit incident details
- Update severity
- Change incident status
- Replace images

---

## Delete
Incidents can be:
- Deleted manually
- Automatically removed after 3 false report votes

---

# Community Verification System

The application includes a verification system to improve report reliability.

## Features
- Users can **Confirm** incidents
- Users can **Flag** false reports
- One vote allowed per student number
- Prevents spam and abuse

## Verification Rules

| Action | Result |
|---|---|
| **3 Confirmations** | Verified Badge Added |
| **3 False Votes** | Incident Automatically Deleted |

---

# User Interface Features

Built entirely with:
- Jetpack Compose
- Material Design 3

## UI Highlights
- Animated login screen
- Rotating UKZN logo
- Dark mode support
- Light mode support
- Modern card-based layouts
- Responsive design

## Search & Filtering
- Real-time search
- Filter chips for:
  - Critical
  - Moderate
  - Low
  - Active
  - Resolved
  - Verified

---

# Statistics Dashboard

The application includes a live dashboard showing:
- Total incidents
- Active incidents
- Resolved incidents
- Critical incidents
- Verified incidents

---

# Main Screens

1. Login Screen  
2. Sign Up Screen  
3. Incident List Screen  
4. Report Incident Screen  
5. Incident Detail Screen  
6. Edit Incident Screen  
7. Statistics Dashboard  
8. AI ChatBot Screen  

---

# Key Features Summary

- AI Severity Detection  
- Voice Recognition Reporting  
- Community Verification  
- Real-Time Search & Filters  
- Persistent Local Storage   
- Dark Mode Support  
- Photo Evidence Upload  
- Modern Material Design UI  
- Secure Authentication System  

---

# Conclusion

The **UKZN Westville Smart Emergency Response System** demonstrates how modern mobile technologies, AI features, and cloud-ready architecture can be combined to improve campus safety.

The application provides:
- Fast emergency reporting
- Intelligent incident management
- Secure user interaction
- Modern Android development practices

This project successfully implements:
- Mobile cloud concepts
- Native Android development
- AI-powered functionality
- Persistent local storage
- Networking integration
- CRUD operations
- Secure authentication

---

# Developed For

**UKZN Westville Campus**  
Mobile Cloud Implementation Project  
2026
