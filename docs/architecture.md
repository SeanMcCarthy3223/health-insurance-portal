# Health Insurance Web Application Architecture

## Overview
This document outlines the architecture for a legacy-style Java web application that simulates a health insurance provider / Medicare + Medicaid procurement system. The application is designed with a clear separation of concerns to facilitate future migration to modern frameworks like Spring Boot.

## Technology Stack
- **Java Version**: Java 8 or 11
- **Web Technology**: Servlet API 4.0, JSP 2.3, JSTL 1.2
- **Database**: H2 Database (embedded)
- **Build Tool**: Maven
- **Server**: Apache Tomcat 9
- **Authentication**: Custom session-based authentication
- **Logging**: Log4j 2
- **Unit Testing**: JUnit 5

## Package Structure
The application follows a modular package structure to ensure clear separation of concerns:

```
com.healthinsurance
├── controller        # Servlet controllers handling HTTP requests
├── service           # Business logic layer
├── dao               # Data Access Objects for database operations
├── model             # Domain model classes
├── util              # Utility classes
├── filter            # Servlet filters for authentication, logging, etc.
├── listener          # Servlet context and session listeners
└── exception         # Custom exception classes
```

## Component Interactions
1. **Controllers (Servlets)**: Handle HTTP requests, validate input, delegate to services, and forward to JSP views
2. **Services**: Implement business logic, coordinate between multiple DAOs, and handle transactions
3. **DAOs**: Perform CRUD operations on the database
4. **Models**: Represent domain entities and data transfer objects
5. **Filters**: Intercept requests for authentication, logging, etc.
6. **Listeners**: Initialize application resources and manage session lifecycle

## Database Schema
The application will use an H2 embedded database with the following tables:
- **Users**: Store user account information
- **Roles**: Define user roles (Admin, Agent, Customer)
- **Policies**: Store insurance policy details
- **Claims**: Track insurance claims
- **Beneficiaries**: Store information about policy beneficiaries
- **Payments**: Track premium payments

## Authentication Flow
1. User submits login credentials
2. Authentication servlet validates credentials against the database
3. On successful authentication, create a session and store user information
4. Use filter to protect restricted resources
5. Implement role-based access control for different user types

## Migration Path to Modern Frameworks
The application is designed to facilitate future migration to Spring Boot:
- Clear separation between controllers, services, and DAOs
- Minimal coupling between components
- Use of interfaces for service and DAO layers
- Dependency injection through constructor parameters
- Configuration isolated in specific classes

## Web Application Structure
```
/WEB-INF
├── web.xml           # Servlet configuration
├── classes/          # Compiled Java classes
├── lib/              # JAR dependencies
└── views/            # JSP views
    ├── admin/        # Admin interface views
    ├── user/         # User interface views
    ├── shared/       # Shared components (header, footer, etc.)
    └── error/        # Error pages
```

## Error Handling Strategy
- Custom exception classes for different error types
- Global error handler servlet
- Custom error pages for different HTTP status codes
- Comprehensive logging of errors

This architecture ensures a robust, maintainable application that follows best practices for legacy Java web development while providing a clear path for future modernization.
