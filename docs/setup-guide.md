# Health Insurance Web Application - Local Setup Guide

This document provides comprehensive instructions for setting up and running the Health Insurance Web Application locally using Visual Studio Code.

## Table of Contents
1. [Prerequisites](#prerequisites)
2. [Installing Java Development Kit (JDK)](#installing-java-development-kit-jdk)
3. [Setting up Maven](#setting-up-maven)
4. [Installing Visual Studio Code](#installing-visual-studio-code)
5. [Installing Required VS Code Extensions](#installing-required-vs-code-extensions)
6. [Importing the Project](#importing-the-project)
7. [Building the Project](#building-the-project)
8. [Running the Application](#running-the-application)
9. [Accessing the Application](#accessing-the-application)
10. [Database Configuration](#database-configuration)
11. [Troubleshooting](#troubleshooting)
12. [Migration Path](#migration-path)

## Prerequisites

Before you begin, ensure your system meets the following requirements:
- Windows, macOS, or Linux operating system
- Internet connection for downloading required software
- At least 4GB of RAM (8GB recommended)
- At least 2GB of free disk space

## Installing Java Development Kit (JDK)

The application requires Java 8 or Java 11. Here's how to install it:

### Windows
1. Download the JDK installer from [Oracle's website](https://www.oracle.com/java/technologies/javase-downloads.html) or use OpenJDK from [AdoptOpenJDK](https://adoptopenjdk.net/)
2. Run the installer and follow the installation wizard
3. Set the JAVA_HOME environment variable:
   - Right-click on 'This PC' or 'My Computer' and select 'Properties'
   - Click on 'Advanced system settings'
   - Click on 'Environment Variables'
   - Under 'System variables', click 'New'
   - Set Variable name as 'JAVA_HOME'
   - Set Variable value as the JDK installation path (e.g., C:\Program Files\Java\jdk1.8.0_291)
4. Add Java to the PATH:
   - In the same Environment Variables window, find the 'Path' variable under 'System variables'
   - Click 'Edit'
   - Click 'New' and add '%JAVA_HOME%\bin'
   - Click 'OK' to close all dialogs

### macOS
1. Download the JDK installer from Oracle's website or use Homebrew:
   ```
   brew install --cask adoptopenjdk8
   ```
   or for Java 11:
   ```
   brew install --cask adoptopenjdk11
   ```
2. Follow the installation instructions

### Linux
1. Use your distribution's package manager:
   - Ubuntu/Debian:
     ```
     sudo apt update
     sudo apt install openjdk-8-jdk
     ```
     or for Java 11:
     ```
     sudo apt update
     sudo apt install openjdk-11-jdk
     ```
   - Fedora/CentOS:
     ```
     sudo dnf install java-1.8.0-openjdk-devel
     ```
     or for Java 11:
     ```
     sudo dnf install java-11-openjdk-devel
     ```

### Verify Installation
Open a terminal or command prompt and run:
```
java -version
javac -version
```
You should see the version information for the installed JDK.

## Setting up Maven

Maven is required to build and manage the project dependencies.

### Windows
1. Download the latest Maven binary zip archive from the [Apache Maven website](https://maven.apache.org/download.cgi)
2. Extract the archive to a directory of your choice (e.g., C:\Program Files\Apache\maven)
3. Set the M2_HOME environment variable:
   - Follow the same steps as for JAVA_HOME
   - Set Variable name as 'M2_HOME'
   - Set Variable value as the Maven installation directory
4. Add Maven to the PATH:
   - Edit the 'Path' variable
   - Add '%M2_HOME%\bin'

### macOS
1. Install Maven using Homebrew:
   ```
   brew install maven
   ```

### Linux
1. Use your distribution's package manager:
   - Ubuntu/Debian:
     ```
     sudo apt update
     sudo apt install maven
     ```
   - Fedora/CentOS:
     ```
     sudo dnf install maven
     ```

### Verify Installation
Open a terminal or command prompt and run:
```
mvn -version
```
You should see the version information for the installed Maven.

## Installing Visual Studio Code

1. Download Visual Studio Code from the [official website](https://code.visualstudio.com/)
2. Run the installer and follow the installation wizard
3. Launch VS Code after installation

## Installing Required VS Code Extensions

1. Open VS Code
2. Go to the Extensions view by clicking on the Extensions icon in the Activity Bar on the side of the window or pressing `Ctrl+Shift+X`
3. Install the following extensions:
   - **Extension Pack for Java** (Microsoft)
   - **Maven for Java** (Microsoft)
   - **Tomcat for Java** (Microsoft)
   - **Spring Boot Extension Pack** (Pivotal) - Optional, but helpful for future migration

## Importing the Project

1. Clone or download the project to your local machine
2. Open VS Code
3. Click on 'File' > 'Open Folder' and select the project's root directory (health-insurance-webapp)
4. VS Code will automatically detect the Maven project and start downloading dependencies
5. If prompted to import the project, click 'Yes'

## Building the Project

1. Open the Terminal in VS Code by clicking on 'Terminal' > 'New Terminal'
2. Navigate to the project's root directory if you're not already there
3. Run the following command to build the project:
   ```
   mvn clean package
   ```
4. Maven will download all dependencies, compile the code, and create a WAR file in the 'target' directory

## Running the Application

There are two ways to run the application:

### Using Maven Tomcat Plugin
1. In the terminal, run:
   ```
   mvn tomcat7:run
   ```
2. The application will start on port 8080 by default

### Using VS Code Tomcat Extension
1. Install the Tomcat server locally if you haven't already
2. In VS Code, click on the Tomcat extension icon in the Activity Bar
3. Click on the '+' button to add a Tomcat server
4. Browse to your Tomcat installation directory
5. Right-click on the WAR file in the 'target' directory and select 'Run on Tomcat Server'

## Accessing the Application

1. Open a web browser
2. Navigate to `http://localhost:8080/health-insurance-webapp`
3. You should see the application's home page

### Default Login Credentials
- Admin User:
  - Username: admin
  - Password: password
- Demo User:
  - Username: demo
  - Password: password

## Database Configuration

The application uses an embedded H2 database by default, which requires no additional configuration. However, if you want to customize the database settings:

1. Open `src/main/webapp/WEB-INF/web.xml`
2. Modify the following context parameters:
   ```xml
   <context-param>
       <param-name>dbUrl</param-name>
       <param-value>jdbc:h2:~/healthinsurance;AUTO_SERVER=TRUE</param-value>
   </context-param>
   <context-param>
       <param-name>dbUser</param-name>
       <param-value>sa</param-value>
   </context-param>
   <context-param>
       <param-name>dbPassword</param-name>
       <param-value></param-value>
   </context-param>
   ```

### Accessing the H2 Console
1. While the application is running, navigate to `http://localhost:8080/health-insurance-webapp/h2-console`
2. Enter the JDBC URL, username, and password as configured in web.xml
3. Click 'Connect' to access the database console

## Troubleshooting

### Common Issues and Solutions

#### Maven Build Fails
- Ensure you have the correct JDK version installed
- Check your internet connection for downloading dependencies
- Try running with the `-U` flag to force update dependencies:
  ```
  mvn clean package -U
  ```

#### Application Won't Start
- Check if port 8080 is already in use by another application
- Verify that the Tomcat server is properly configured
- Check the logs for specific error messages

#### Database Connection Issues
- Ensure the H2 database file path is accessible and writable
- Check if another process is locking the database file
- Verify the database credentials in web.xml

#### "Class Not Found" Errors
- Ensure all dependencies are correctly specified in pom.xml
- Rebuild the project with `mvn clean package`
- Check if the WAR file is correctly deployed to Tomcat

## Migration Path

This application is designed with a clear separation of concerns to facilitate future migration to modern frameworks like Spring Boot. Here's a high-level migration path:

1. **Controller Layer Migration**:
   - Replace servlet controllers with Spring MVC controllers
   - Map URL patterns using annotations instead of web.xml

2. **Service Layer Migration**:
   - Add Spring annotations (@Service) to service classes
   - Replace manual dependency injection with Spring's dependency injection

3. **DAO Layer Migration**:
   - Replace JDBC code with Spring Data JPA repositories
   - Define entity mappings using JPA annotations

4. **Configuration Migration**:
   - Replace web.xml with Spring Boot application properties
   - Replace manual database configuration with Spring Boot auto-configuration

5. **View Layer Migration**:
   - Keep JSP views initially, then gradually migrate to Thymeleaf or other template engines

The modular architecture of this application makes it possible to migrate one layer at a time, ensuring a smooth transition to Spring Boot or other modern frameworks.
