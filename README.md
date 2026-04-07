🚀 Automated Customer Support Ticketing System

A backend-driven customer support platform that automates ticket creation, classification, 
and routing using a guided chatbot and rule-based NLP logic. Designed to reduce manual effort and improve response efficiency.

📌 Features
🤖 Guided chatbot for collecting user issues
🧠 Rule-based NLP classification (Login, Payment, General)
🚨 Automatic priority detection (Urgent / Medium / Low)
🔄 Smart ticket routing to appropriate admin levels
🔐 JWT-based authentication and role-based access control
⚙️ n8n workflow automation for notifications and processing
📊 Structured ticket lifecycle management

🏗 Tech Stack
Backend: Spring Boot
Frontend: React Native
Database: PostgreSQL
Automation: n8n
Security: JWT Authentication + RBAC
Deployment: Docker Compose

🔄 System Workflow
1 User interacts with chatbot
2 Provides issue description
3 System classifies query (login/payment/general)
4 Detects urgency based on user input
5 Backend creates ticket
6 Ticket is routed to appropriate admin level
7 n8n triggers automation (notifications/workflows)
8 Admin processes and updates ticket

👥 User Roles
Admin → Full access (manage + handle tickets)
Operator → Handle assigned tickets
Viewer → Read-only access for monitoring

🔐 API Highlights
Authentication with JWT
Secure REST APIs for ticket creation & management
Role-based access control for endpoints

🚧 Challenges Solved
Prevented duplicate ticket handling
Designed clean ticket lifecycle
Managed role-based authorization securely
Integrated backend with automation workflows

📈 Learning Outcomes
Backend system design with Spring Boot
JWT authentication & RBAC implementation
Workflow automation using n8n
Docker-based deployment
Real-world ticketing system architecture

📌 Future Improvements
Add real NLP/ML model for smarter classification
Email & notification service integration
Dashboard analytics for admins
Multi-language support

👨‍💻 Author
Naman Chaturvedi
