
# 🛡️ ID-Check - Plateforme de Vérification d'Identité

> **Système complet de vérification d'authenticité des documents officiels marocains**

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Angular](https://img.shields.io/badge/Angular-DD0031?style=for-the-badge&logo=angular&logoColor=white)
![Microservices](https://img.shields.io/badge/Microservices-FF6F61?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)

## 🎯 Overview
Solution microservices complète pour la validation sécurisée des documents d'identité, intégrant :
- **Upload & stockage sécurisé** des documents
- **Extraction OCR** des données textuelles
- **Analyse intelligente** pour détecter les fraudes
- **Dashboard admin** avec monitoring en temps réel

## 📊 Features
✅ **Authentification JWT sécurisée**  
✅ **Architecture microservices scalable**  
✅ **Upload de documents avec validation**  
✅ **Extraction OCR via Tesseract**  
✅ **API Gateway avec load balancing**  
✅ **Frontend Angular 19 moderne**  
✅ **Base de données MySQL relationnelle**  

## Architecture Microservices

┌─────────────────────────────────────────────────────────────────────────┐
│                         Frontend Angular (4200)                          │
└─────────────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────────────┐
│                         API Gateway (8080)                               │
│                    Centralise tous les appels API                        │
└─────────────────────────────────────────────────────────────────────────┘
                                    │
        ┌───────────────┬───────────┴───────────┬───────────────┐
        ▼               ▼                       ▼               ▼
┌───────────────┐ ┌───────────────┐ ┌───────────────────┐ ┌─────────────────┐
│ auth-service  │ │ user-service  │ │ document-service  │ │verification-svc │
│    (8082)     │ │    (8083)     │ │      (8084)       │ │     (8085)      │
│               │ │               │ │                   │ │                 │
│ - Login       │ │ - CRUD Users  │ │ - Upload docs     │ │ - Verify docs   │
│ - Register    │ │ - Profiles    │ │ - Store files     │ │ - OCR/Extract   │
│ - JWT Tokens  │ │               │ │                   │ │ - AI Analysis   │
└───────────────┘ └───────────────┘ └───────────────────┘ └─────────────────┘
        │               │                   │                     │
        └───────────────┴───────────────────┴─────────────────────┘
                                    │
                                    ▼
                    ┌───────────────────────────────┐
                    │     MySQL Database            │
                    │   verification_identite       │
                    └───────────────────────────────┘
```


## Services

| Service | Port | Description |
|---------|------|-------------|
| **API Gateway** | 8080 | Point d'entrée unique, routing, CORS |
| **auth-service** | 8082 | Authentification JWT (login/register) |
| **user-service** | 8083 | Gestion des utilisateurs |
| **document-service** | 8084 | Upload et stockage des documents |
| **verification-service** | 8085 | Vérification + OCR + extraction données |
| **Frontend Angular** | 4200 | Interface utilisateur moderne |

## Prérequis

- Java 17+
- Node.js 18+
- MySQL 8.0+
- Maven 3.8+
- Tesseract OCR (optionnel, pour l'extraction de texte)

## Installation

### 1. Base de données
```sql
CREATE DATABASE verification_identite;

### 2. Backend (Microservices)

```bash
# API Gateway
cd api-gateway
mvn spring-boot:run

# Auth Service
cd auth-service/auth-service
mvn spring-boot:run

# User Service
cd user-service/user-service
mvn spring-boot:run

# Document Service
cd document-service/document-service
mvn spring-boot:run

# Verification Service
cd verification-service/verification-service
mvn spring-boot:run
```

### 3. Frontend Angular

```bash
cd frontend
npm install
ng serve
```

## Endpoints API (via Gateway - port 8080)

### Auth
- `POST /api/auth/register` - Inscription
- `POST /api/auth/login` - Connexion

### Users
- `GET /api/users` - Liste des utilisateurs
- `GET /api/users/{id}` - Détails utilisateur

### Documents
- `POST /api/documents/upload` - Upload document
- `GET /api/documents` - Liste documents
- `GET /api/documents/{id}` - Détails document
- `DELETE /api/documents/{id}` - Supprimer document

### Verifications
- `POST /api/verifications/verify` - Vérifier un document
- `GET /api/verifications` - Liste vérifications
- `GET /api/verifications/user/{userId}` - Vérifications d'un utilisateur

## Technologies

- **Backend**: Spring Boot 3.1.5, Spring Cloud Gateway, OpenFeign
- **Frontend**: Angular 19, Bootstrap 5, SCSS
- **Database**: MySQL 8, Spring Data JPA
- **OCR**: Tesseract (tess4j)
- **Auth**: JWT

## Structure du projet

```
ID-Check/
├── api-gateway/              # API Gateway (port 8080)
├── auth-service/             # Service d'authentification
├── user-service/             # Service utilisateurs
├── document-service/         # Service documents
├── verification-service/     # Service vérification + OCR
├── frontend/                 # Application Angular
└── README.md

## 📸 Screenshots
Login Page
<img width="1907" height="905" alt="scren1" src="https://github.com/user-attachments/assets/19a8f03b-e394-431e-9b18-c568b28537fb" />
Dashboard page
<img width="972" height="515" alt="scren2" src="https://github.com/user-attachments/assets/11d2968e-8562-445a-ba39-fe3f5a769213" />
Upload page
<img width="975" height="541" alt="screen3" src="https://github.com/user-attachments/assets/a1fbdf7c-a6a3-41cb-be04-f17c6d2af5fa" />
Verification Page
<img width="971" height="537" alt="screen4" src="https://github.com/user-attachments/assets/3a8d44eb-bc9c-4f69-8c38-767748fd7abb" />

## 👩‍💻 Développeuse
**Soukaina Sbaiti** - Étudiante ingénieure en informatique à l'EMSI  
🔗 LinkedIn : https://www.linkedin.com/in/sbaiti-soukaina-a4a0ab2a2/
🐙 GitHub : https://github.com/Soukainasbaiti 
📧 Contact : sbaitisoukaina15@gmail.com

## 📄 License
Projet académique développé dans le cadre du diplôme d'ingénieur à l'EMSI.
© 2025
