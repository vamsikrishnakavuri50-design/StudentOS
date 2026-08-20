# StudentOS

## Description

StudentOS is a student productivity platform.

## Features

- JWT Authentication
- Dashboard
- Skills Management
- Projects Management
- Roadmaps
- Analytics
- Resume Generator

## Tech Stack

- Java 17
- Spring Boot
- PostgreSQL
- JWT
- Swagger
- Maven

## Modules

### Authentication

POST /api/auth/login

### Skills

POST /api/skills

GET /api/skills

### Projects

POST /api/projects

GET /api/projects

### Resume

GET /api/resume

GET /api/resume/pdf## Project Structure

```text
com.studentos
│
├── auth
├── user
├── dashboard
├── skill
├── project
├── roadmap
├── analytics
├── recommendation
├── resume
├── exception
└── config
```## APIs

### Authentication

POST /api/auth/login

### Skills

POST /api/skills
GET /api/skills
PUT /api/skills/{id}
DELETE /api/skills/{id}

### Projects

POST /api/projects
GET /api/projects
PUT /api/projects/{id}
DELETE /api/projects/{id}

### Resume

GET /api/resume
GET /api/resume/pdf## Tech Stack

- Java 17
- Spring Boot 3.5.16
- Spring Security
- JWT Authentication
- PostgreSQL
- Maven
- Swagger
- Lombok
- iText PDF## Future Scope

- AI Study Planner
- Internship Recommendation System
- Resume AI Suggestions
- Notifications
- Admin Dashboard## Run Project

```bash
mvn clean install
mvn spring-boot:run
```# 🎓 StudentOS

**From Syllabus to Success, Learn Smarter. Grow Faster.**

StudentOS is an intelligent student productivity platform that helps students track skills, manage projects, generate learning roadmaps, view analytics, and build resumes.## ✨ Features

- 🔐 JWT Authentication & Authorization
- 📊 Personalized Dashboard
- 🛠 Skills Management System
- 📁 Project Tracking System
- 🗺 Auto Roadmap Generation
- 🔄 Skill ↔ Roadmap Synchronization
- 📈 Analytics & Progress Tracking
- 📄 Resume JSON Generator
- 📑 Resume PDF Generator
- 🎯 Recommendation Engine## 🏗 Architecture

```text
Client
   ↓
Spring Security + JWT
   ↓
Controllers
   ↓
Services
   ↓
Repositories
   ↓
PostgreSQL
```## 📂 Package Structure

```text
com.studentos
│
├── auth
├── user
├── dashboard
├── skill
├── project
├── roadmap
├── analytics
├── recommendation
├── resume
├── exception
├── security
└── config
```## 🗄 Database Tables

- users
- skills
- projects
- roadmaps## 🚀 APIs

### Authentication
POST /api/auth/login

### Dashboard
GET /api/dashboard

### Skills
POST /api/skills
GET /api/skills
PUT /api/skills/{id}
DELETE /api/skills/{id}

### Projects
POST /api/projects
GET /api/projects
PUT /api/projects/{id}
DELETE /api/projects/{id}

### Roadmaps
POST /api/roadmaps/generate
GET /api/roadmaps

### Analytics
GET /api/analytics

### Resume
GET /api/resume
GET /api/resume/pdf## 🛠 Tech Stack

- Java 17
- Spring Boot 3.5.16
- Spring Security
- JWT
- PostgreSQL
- Maven
- Swagger
- Lombok
- iText PDF## 🔮 Future Scope

- AI Study Planner
- Internship Recommendation System
- AI Resume Suggestions
- Notifications
- Admin Dashboard