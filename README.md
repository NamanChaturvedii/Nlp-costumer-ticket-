# Automated Customer Support Ticketing System

A backend-driven customer support platform that automates ticket creation, classification, and routing using a guided chatbot and rule-based NLP logic. Designed to reduce manual effort and improve response efficiency.

---

## System Workflow

```
User interacts with chatbot
        │
        ▼
Provides issue description
        │
        ▼
System classifies query  ──  Login / Payment / General
        │
        ▼
Detects urgency  ──  Urgent / Medium / Low
        │
        ▼
Backend creates ticket
        │
        ▼
Ticket routed to appropriate admin level
        │
        ▼
n8n triggers automation  ──  Notifications / Workflows
        │
        ▼
Admin processes and updates ticket
```

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Spring Boot |
| Frontend | React Native |
| Database | PostgreSQL |
| Automation | n8n |
| Security | JWT Authentication + RBAC |
| Deployment | Docker Compose |

---

## Key Features

- 🤖 **Guided chatbot** for structured issue collection
- 🧠 **Rule-based NLP classification** — Login, Payment, General
- 🚨 **Automatic priority detection** — Urgent / Medium / Low
- 🔄 **Smart ticket routing** to appropriate admin levels
- 🔐 **JWT authentication** with role-based access control
- ⚙️ **n8n workflow automation** for notifications and processing
- 📊 **Structured ticket lifecycle** management

---

## User Roles

| Role | Access Level |
|---|---|
| `Admin` | Full access — manage and handle all tickets |
| `Operator` | Handle assigned tickets |
| `Viewer` | Read-only access for monitoring |

---

## API Highlights

```
POST /auth/login              → JWT authentication
POST /auth/register           → Register new user

POST /tickets                 → Create a new ticket
GET  /tickets                 → Get tickets (role-scoped)
PUT  /tickets/{id}            → Update ticket status
DELETE /tickets/{id}          → Delete ticket (Admin only)
```

All protected endpoints require:
```
Authorization: Bearer <token>
```

---

## Getting Started

### Prerequisites
- Java 21
- Maven
- PostgreSQL
- n8n (self-hosted)
- Docker & Docker Compose

### Run with Docker
```bash
git clone <your-repo-link>
cd project-folder
docker-compose up --build
```

### Run Locally
```bash
mvn spring-boot:run
```

---

## Challenges Solved

| Challenge | Solution |
|---|---|
| Duplicate ticket handling | Deduplication logic at ticket creation |
| Clean ticket lifecycle | Defined status states with controlled transitions |
| Role-based authorization | RBAC middleware on all protected endpoints |
| Backend-automation integration | n8n webhook triggers on ticket events |

---

## Future Improvements

- [ ] Real NLP/ML model for smarter classification
- [ ] Email & notification service integration
- [ ] Admin dashboard with analytics
- [ ] Multi-language support
- [ ] SLA tracking and breach alerts

---

## Author

**Naman Chaturvedi**  
B.Tech CSE · VIT Bhopal University  
AWS Certified (SAA-C03, CLF-C02)
