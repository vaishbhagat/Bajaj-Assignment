# Bajaj Finserv Health - Java Assignment

## Project Overview
Spring Boot application that automatically:
1. Generates a webhook on startup
2. Solves the SQL problem based on registration number
3. Submits the solution to the webhook URL with JWT authentication

## Requirements
- Java 8+
- Maven 3.6+
- Spring Boot 2.7.0

## Build & Run
```bash
# Build the project
mvn clean package

# Run the application
java -jar target/bajaj-finserv-assignment-1.0.0.jar

Features
Automatic execution on application startup

REST API integration using RestTemplate

JWT authentication for webhook submission

SQL problem solving based on registration number

SQL Solution
The application solves Question 1 (for odd registration numbers) which requires:

Counting employees younger than each employee within their department

Grouping by department

Ordering by EMP_ID in descending order


### 3. Build and Package

After creating all files, run these commands in the project root directory:

```bash
# Build the project
mvn clean package

# This will create: target/bajaj-finserv-assignment-1.0.0.jar

4. Run the Application
bash
java -jar target/bajaj-finserv-assignment-1.0.0.jar

5. Create Zip File
Once everything is working, create a zip file:

bash
# On Windows
powershell Compress-Archive -Path bajaj-finserv-assignment -DestinationPath bajaj-finserv-assignment.zip

# On Linux/Mac
zip -r bajaj-finserv-assignment.zip bajaj-finserv-assignment/