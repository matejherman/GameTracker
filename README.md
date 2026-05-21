# GameTracker

## Description
GameTracker is a simple Java-based web application designed to track video games played by different users across various platforms. It allows users to easily see who played which game and on what console. 

The primary focus of this project is the implementation of the MVVM architecture. The backend is powered by **Spring Boot**, which manages the business logic and connects to a **PostgreSQL** database using JPA/Hibernate entities. The frontend is a clean web interface built with **HTML and CSS**, using **JavaScript** for user side logic.

## Tech Stack
* **Backend:** Java, Spring Boot, Spring Data JPA
* **Database:** PostgreSQL, Docker (via docker-compose)
* **Frontend:** HTML, CSS, JavaScript
* **Build Tool:** Gradle

## Visuals

<img width="2428" height="3134" alt="image" src="https://github.com/user-attachments/assets/09637e8a-e209-4208-a464-6c81cb48379e" />

## Installation & Setup

To run this project locally, follow these steps:

1. **Clone the repository:**
   ```bash
   git clone https://github.com/matejherman/GameTracker.git
   cd your-repo-name
   
```
```
2. **Start the database:**
   Make sure you have Docker installed and running. Then, start the PostgreSQL container:

```bash
   docker-compose up -d
   
```

3. **Build and run the application:**
   Use the Gradle wrapper to build and start the Spring Boot server:
   ```bash
   ./gradlew bootRun
   
```
```
4. **Access the application:**
   Open your web browser and go to `http://localhost:8080`.

## Project Status
**Completed.** This project was developed as part of a school curriculum and has been successfully presented.
