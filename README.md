# Finance Dashboard Backend (Spring Boot)

# FinancialDashboard
This project is a backend system for managing financial records and providing dashboard analytics.  It includes user management, role-based access control, financial record CRUD operations, and summary APIs.

# Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- H2 Database
- Postman (for testing)

# Features
- User and Role Management
- Financial Records CRUD
- Record Filtering
- Dashboard Summary APIs
- Role-Based Access Control

# API Endpoints
POST   /users
GET    /users

POST   /records?role=ADMIN
GET    /records?role=ANALYST
PUT    /records/{id}?role=ADMIN
DELETE /records/{id}?role=ADMIN

GET    /dashboard/summary

# How to Run
1. Clone the repository
2. Open in IntelliJ
3. Run FinanceDashboardApplication
4. Access APIs at http://localhost:8080

# Notes
- Uses H2 in-memory database
- Role is passed as query parameter (for simplicity)
- Enum values must be uppercase
