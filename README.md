# Task Management System

A comprehensive role-based task management system built with Spring Boot backend and vanilla HTML/CSS/JavaScript frontend. This system enables organizations to manage projects and tasks efficiently through role-based access control.

## 🚀 Features

### Role-Based Access Control
- **Admin**: Complete system access - user management, project creation, view all tasks
- **Project Manager**: Create tasks, assign to employees, manage projects, view team tasks
- **Employee**: View assigned tasks, update task status only

### Core Functionality
- User authentication and role-based routing
- Project creation and management
- Task assignment with status tracking (TODO → IN_PROGRESS → DONE)
- Smart employee filtering by task type specialization
- Real-time task status updates
- Responsive web design for all devices

### Task Types Supported
- Frontend Development
- Backend Development
- Testing
- DevOps
- Marketing
- Design
- Other

## 🛠 Technology Stack

### Backend
- **Framework**: Spring Boot 4.0.5
- **Language**: Java 17
- **Database**: MySQL 8.0
- **ORM**: JPA/Hibernate
- **Build Tool**: Maven
- **Architecture**: MVC with Repository Pattern

### Frontend
- **Languages**: HTML5, CSS3, JavaScript (ES6+)
- **Design**: Responsive web design
- **API Communication**: Fetch API
- **State Management**: LocalStorage

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher
- Git

## 🚀 Quick Start

### 1. Clone the Repository
```bash
git clone https://github.com/harishiqbal05/task_management_system.git
cd task_management_system
```

### 2. Database Setup
```sql
CREATE DATABASE taskdb;
```

Update database credentials in `backend/backend/src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskdb
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Backend Setup
```bash
cd backend/backend
mvn clean install
mvn spring-boot:run
```
The backend will start on `http://localhost:8080`

### 4. Frontend Setup
```bash
cd frontend
```
Open any of the following HTML files in your browser:
- `login.html` - Login page
- `admin.html` - Admin dashboard
- `manager.html` - Manager dashboard  
- `employee.html` - Employee dashboard

## 📁 Project Structure

```
Task Management/
├── backend/
│   └── backend/
│       ├── src/main/java/com/task/backend/
│       │   ├── controller/          # REST API controllers
│       │   │   ├── AdminController.java
│       │   │   ├── AuthController.java
│       │   │   ├── EmployeeController.java
│       │   │   └── ManagerController.java
│       │   ├── entity/             # JPA entities
│       │   │   ├── User.java
│       │   │   ├── Project.java
│       │   │   └── Task.java
│       │   ├── repository/         # JPA repositories
│       │   │   ├── UserRepo.java
│       │   │   ├── ProjectRepo.java
│       │   │   └── TaskRepo.java
│       │   └── BackendApplication.java
│       ├── src/main/resources/
│       │   └── application.properties
│       └── pom.xml
├── frontend/
│   ├── login.html
│   ├── admin.html
│   ├── manager.html
│   └── employee.html
└── README.md
```

## 🔧 API Endpoints

### Authentication
- `POST /auth/login` - User authentication

### Admin Endpoints
- `GET/POST/PUT/DELETE /admin/user/*` - User management
- `GET/POST/PUT/DELETE /admin/project/*` - Project management
- `GET /admin/tasks` - View all tasks

### Manager Endpoints
- `GET /manager/projects` - View all projects
- `GET /manager/employees` - View all employees
- `GET /manager/employees/tasktype/{taskType}` - Filter employees by task type
- `POST /manager/task` - Create and assign tasks
- `GET /manager/tasks` - View all tasks
- `GET /manager/tasks/project/{projectId}` - View tasks by project

### Employee Endpoints
- `GET /employee/{id}` - View assigned tasks
- `PUT /employee/{taskId}?status={status}` - Update task status

## 🗄 Database Schema

### Users Table
- `id` (Long, Primary Key, Auto-generated)
- `username` (String)
- `password` (String)
- `role` (String: ADMIN, PROJECT_MANAGER, EMPLOYEE)
- `employeeRole` (String: FRONTEND, BACKEND, TESTER, DEVOPS, MARKETING, DESIGNER, OTHER)
- `email` (String)
- `fullName` (String)

### Projects Table
- `id` (Long, Primary Key, Auto-generated)
- `name` (String)

### Tasks Table
- `id` (Long, Primary Key, Auto-generated)
- `title` (String)
- `description` (String)
- `status` (String: TODO, IN_PROGRESS, DONE)
- `userId` (Long, Foreign Key to Users)
- `projectId` (Long, Foreign Key to Projects)
- `taskType` (String: FRONTEND, BACKEND, TESTER, DEVOPS, MARKETING, DESIGNER, OTHER)
- `createdAt` (LocalDateTime)
- `updatedAt` (LocalDateTime)

## 🎯 Usage Examples

### Default Admin Credentials
- Username: `admin`
- Password: `admin123`
- Role: `ADMIN`

### Creating a Task (Manager)
1. Login as Project Manager
2. Select a project
3. Choose task type and assign to appropriate employee
4. Add task title and description
5. Task is automatically created with TODO status

### Updating Task Status (Employee)
1. Login as Employee
2. View assigned tasks
3. Click update button to change status
4. Status progression: TODO → IN_PROGRESS → DONE

## 🔒 Security Notes

This is a demonstration project with basic authentication. For production use:
- Implement JWT token-based authentication
- Add password encryption (BCrypt)
- Implement proper session management
- Add input validation and sanitization
- Enable HTTPS
- Implement rate limiting

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 Future Enhancements

- [ ] Email notifications for task assignments
- [ ] File attachment support for tasks
- [ ] Advanced reporting and analytics
- [ ] Task comments and collaboration
- [ ] Integration with project management tools
- [ ] Mobile application
- [ ] Real-time updates with WebSockets
- [ ] Advanced user permissions
- [ ] Task dependencies and Gantt charts

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👤 Author

**Harish Iqbal**
- GitHub: [@harishiqbal05](https://github.com/harishiqbal05)

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- MySQL for the robust database solution
- All contributors and users of this project

---

⭐ If you find this project helpful, please give it a star!
