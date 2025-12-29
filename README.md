"# ID-Check - Système de Vérification d'Identité

## Architecture Microservices

```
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
```
Importer le schéma SQL fourni.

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
```" 
# ID-Check
