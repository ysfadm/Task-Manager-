# Task Manager API

A modern Spring Boot task management application with a responsive web interface. Provides complete CRUD functionality for task management with in-memory storage.

## Project Overview

**Task Manager** is a full-featured task management application built with Spring Boot 3.3.2 and Java 21. It includes:

- RESTful API for task operations
- Beautiful web user interface
- Real-time task updates
- Task status tracking (Pending, In Progress, Done)
- Responsive design for all devices

## Technology Stack

- **Java**: 21 (LTS)
- **Framework**: Spring Boot 3.3.2
- **Server**: Apache Tomcat 10.1.26
- **Build Tool**: Maven 3.8+
- **Frontend**: HTML5, CSS3, JavaScript (Vanilla)
- **Database**: In-memory storage

## Requirements

- Java 21 or higher
- Maven 3.8+

## Installation & Running

### Clone the repository

```bash
git clone <repository-url>
cd Task-Manager
```

### Run the application

```bash
mvn spring-boot:run
```

The application will start on **http://localhost:8080**

### Build the project

```bash
mvn clean compile
```

### Run tests

```bash
mvn test
```

## API Endpoints

### Tasks

| Method | Endpoint      | Description         |
| ------ | ------------- | ------------------- |
| GET    | `/tasks`      | Get all tasks       |
| GET    | `/tasks/{id}` | Get a specific task |
| POST   | `/tasks`      | Create a new task   |
| PUT    | `/tasks/{id}` | Update a task       |
| DELETE | `/tasks/{id}` | Delete a task       |

### Request Body Example (POST/PUT)

```json
{
  "title": "Buy groceries",
  "description": "Milk, bread, eggs, cheese",
  "status": "PENDING"
}
```

### Response Example

```json
{
  "id": 1,
  "title": "Buy groceries",
  "description": "Milk, bread, eggs, cheese",
  "status": "PENDING"
}
```

## Web Interface Features

The application includes a responsive web interface accessible at **http://localhost:8080** with the following features:

### Add Tasks

- Enter task title (required)
- Add optional description
- Select initial status (Pending, In Progress, Done)
- Submit to create the task

### View Tasks

- Display all tasks in a clean list format
- Show task ID, title, description, and status
- Color-coded status badges
- Empty state message when no tasks exist

### Update Tasks

- Change task status with action buttons:
  - **"Start →"**: Move from Pending to In Progress
  - **"Complete ✓"**: Move from In Progress to Done
  - **"Reset"**: Move from Done back to Pending

### Delete Tasks

- Remove tasks with a single click
- Confirmation dialog to prevent accidental deletion
- Immediate UI update after deletion

## Status Values

- **PENDING**: Task is waiting to be started
- **IN_PROGRESS**: Task is currently being worked on
- **DONE**: Task has been completed

## Features

✅ Full CRUD operations for tasks
✅ RESTful API design
✅ Responsive web interface
✅ Real-time updates
✅ Input validation
✅ Error handling
✅ Success notifications
✅ Confirmation dialogs for destructive actions
✅ Mobile-friendly design
✅ Beautiful UI with gradient design

## Notes

- Data is stored in memory and will be cleared when the application restarts
- No external database required
- All data is temporary for the current session
- Perfect for prototyping and testing

## Project Structure

```
Task-Manager/
├── src/
│   ├── main/
│   │   ├── java/com/example/taskmanager/
│   │   │   ├── TaskManagerApplication.java
│   │   │   ├── api/
│   │   │   │   ├── TaskController.java
│   │   │   │   └── TaskRequest.java
│   │   │   ├── model/
│   │   │   │   ├── Task.java
│   │   │   │   └── TaskStatus.java
│   │   │   ├── repository/
│   │   │   │   └── TaskRepository.java
│   │   │   └── service/
│   │   │       └── TaskService.java
│   │   └── resources/
│   │       └── static/
│   │           └── index.html
│   └── test/
│       └── java/com/example/taskmanager/
│           └── TaskManagerApplicationTests.java
├── pom.xml
└── README.md
```

## Development

### Building the JAR

```bash
mvn clean package
```

### Running Tests

```bash
mvn test
```

### Code Quality

The project follows Spring Boot best practices:

- Clean separation of concerns
- Proper exception handling
- Validation with Jakarta Validation
- RESTful API design principles
- Responsive web interface

## Browser Compatibility

The web interface works on all modern browsers:

- Chrome/Edge (latest)
- Firefox (latest)
- Safari (latest)
- Mobile browsers

## Future Enhancements

- Database integration (JPA/Hibernate)
- User authentication
- Task categories/tags
- Due dates and reminders
- Task priority levels
- Task filtering and sorting
- Export/import functionality

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

The MIT License is a permissive open-source license that allows you to:

- ✅ Use this software for any purpose
- ✅ Copy, modify, and distribute the software
- ✅ Use in commercial projects

The only requirement is to include the license notice with distributions.

## Author

Created with Spring Boot and modern web technologies.

---

**Version**: 1.0.0
**Last Updated**: January 2026
