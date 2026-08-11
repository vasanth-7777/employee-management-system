# Employee Management System (EMS)

A full-stack web application to manage employee records, built with a
Spring Boot REST API backend and a React (Vite) frontend.

## 🚀 Tech Stack

**Backend**
- Java, Spring Boot
- Spring Data JPA / Hibernate
- MySQL
- Lombok
- Maven

**Frontend**
- React
- Vite
- CSS (custom design system)
- Axios (API calls)

## 🏗️ Architecture

The backend follows a layered architecture:
Controller → Service → Repository → Entity, with DTOs and a Mapper layer
to separate the API contract from the database model.

## ✨ Features

- Add, view, update, and delete employee records
- Clean, responsive UI
- REST API with proper request/response DTOs
- MySQL-backed persistence

## 📸 Screenshots

### Dashboard
![Dashboard](project-screenshots/Dashboard.png)

### Add Employee
![Add Employee](project-screenshots/Add%20employee.png)

### Employee List
![Employee List](project-screenshots/Employee%20list.png)

## 📂 Project Structure

\```
employee-management-system/
├── ems-frontend/    # React + Vite frontend
├── ems_backend/     # Spring Boot backend
└── screenshots/     # App screenshots
\```

## ⚙️ Getting Started

### Backend
\```bash
cd ems_backend
mvn spring-boot:run
\```

### Frontend
\```bash
cd ems-frontend
npm install
npm run dev
\```

## 🔗 Live Demo

[Portfolio](https://vasanth-7777.github.io/vasanth-portfolio)

## 👤 Author

**Vasanth Raj J**
GitHub: [@vasanth-7777](https://github.com/vasanth-7777)