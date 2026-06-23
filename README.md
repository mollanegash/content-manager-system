# Insurance Content Management System

A high-performance document management service built with Spring Boot, designed for scalability and secure content processing.

## Tech Stack
* **Java 21**
* **Spring Boot 3.x**
* **PostgreSQL**
* **Maven**

## Features
* **Document Storage:** Secure handling and storage of insurance documentation.
* **Audit Logging:** Full lifecycle tracking of document operations.
* **Search:** Efficient retrieval and indexing of stored content.

## Getting Started
1. **Clone the repo:**
   `git clone https://github.com/mollanegash/content-manager-system.git`
2. **Run the database:**
   *(Add your docker-compose instructions here once set up)*
3. **Build and run:**
   `./mvnw spring-boot:run`

## Architecture
This service follows a modular architecture with distinct layers:
* `controller`: Handles API requests.
* `service`: Contains business logic (Document, Storage, Audit).
* `repository`: Data persistence layer.
