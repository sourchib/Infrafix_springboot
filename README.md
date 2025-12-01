# Infrafix - Laporan Warga untuk Infrastruktur

This project is a Java Spring Boot application for managing citizen reports related to infrastructure activities. It provides a robust backend for handling reports, assignments, audits, ratings, and notifications.

## API Documentation

Detailed API documentation will be generated and can be accessed [here](link-to-api-docs-if-available).

## Key Features

*   **Report Management:** Citizens can submit reports regarding infrastructure issues.
*   **Assignment System:** Reports can be assigned to relevant personnel for action.
*   **Audit Trail:** Track changes and actions related to reports.
*   **Rating System:** Users can rate the resolution of reported issues.
*   **Notifications:** Keep users informed about the status of their reports.

## Technologies Used

*   Java
*   Spring Boot
*   Maven
*   MySQL (or other database)
*   JWT for authentication

## Getting Started

### Prerequisites

*   Java Development Kit (JDK) 17 or higher
*   Maven 3.6.x or higher
*   A MySQL database (or other compatible database)

### Setup

1.  **Clone the repository:**
    ```bash
    git clone git@github.com:sourchib/Infrafix_springboot.git
    cd Infrafix_springboot
    ```
2.  **Configure Database:**
    Update `src/main/resources/application.properties` with your database connection details.

    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/infrafix_db
    spring.datasource.username=your_username
    spring.datasource.password=your_password
    spring.jpa.hibernate.ddl-auto=update
    ```
3.  **Build the project:**
    ```bash
    mvn clean install
    ```
4.  **Run the application:**
    ```bash
    mvn spring-boot:run
    ```

The application will start on `http://localhost:8080`.

## API Endpoints

(This section will be populated with specific API endpoints once the documentation is generated or extracted.)

*   `/api/auth` - User authentication
*   `/api/reports` - Manage citizen reports
*   `/api/assignments` - Manage report assignments
*   `/api/audits` - View audit trails
*   `/api/ratings` - Manage ratings
*   `/api/notifications` - Manage notifications
*   `/api/users` - User management
*   `/api/roles` - Role management
*   `/api/categories` - Report categories
*   `/api/status` - Report statuses
*   `/api/progress` - Report progress updates
