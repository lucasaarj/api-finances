# API Finances

A RESTful API for financial control, developed using good software engineering practices.

## Technologies Used
* **Java 21**
* **Spring Boot 4.0.6**
* **PostgreSQL** (using Docker)
* **Lombok**
* **Maven**

## Implemented Features

* **Category CRUD:** creation and listing
* **Transactions CRUD:** creation, listing, updating and deletion
* **Bank Relationship(JPA):** `ManyToOne` link between Transaction and Category.
* **Data Validations:** Use of Jakarta Validation (`@NotBlank`, `@Positive`, `@PastOrPresent`).
* **DTO (Data Transfer Object) pattern:** Use of Java Records to optimize and clean the JSON return from the API.

## How to run the project
1. Start docker from the database docker start `docker start api-finances_db_1`.
2. Start the database container: `sudo docker-compose up -d`.
3. Start the Spring Boot application: `./mvnw spring-boot:run`.
