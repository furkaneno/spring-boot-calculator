# 💻 Spring Boot RESTful Calculator API

This project is a simple yet complete demonstration of a **Microservice-style RESTful API** implemented using the **Java Spring Boot 3** framework. It serves as a strong showcase of key skills required in modern Java development, including **OOP**, **Unit Testing (JUnit)**, and **RESTful API Design**.

---

## ✨ Key Skills Demonstrated

This project directly addresses several technical requirements outlined in a typical backend developer job description:

| Requirement | Demonstration in this Project |
| :--- | :--- |
| **Java Ecosystem (Spring Boot)** | The core application is built with **Spring Boot Starter Web**, showcasing proficiency in the Java ecosystem. |
| **RESTful API Design** | Uses **`@RestController`** and **`@RequestMapping`** to expose calculator operations via clean `GET` endpoints (`/api/v1/calc/add`). |
| **OOP & Design Patterns** | Follows the **Service Layer Pattern**: Business logic resides strictly within the **`CalculatorService`** class, separated from the API handling layer (**`CalculatorController`**). |
| **Unit Testing (JUnit)** | Comprehensive **Unit Tests** are provided in **`CalculatorServiceTest`** using JUnit 5, ensuring the reliability of the business logic. |
| **Test Driven Development (TDD)** | The project structure supports a TDD approach by isolating testable business logic in the Service layer. |
| **Microservices Architecture** | The application functions as a small, self-contained, and independently deployable service instance. |

---

## 🚀 How to Run the Project

### Prerequisites

* Java Development Kit (JDK) **17** or higher.
* Maven.

### Build and Run via Terminal

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/furkaneno/spring-boot-calculator.git](https://github.com/furkaneno/spring-boot-calculator.git)
    cd spring-boot-calculator
    ```

2.  **Clean and build the project:**
    ```bash
    ./mvnw clean install
    ```

3.  **Run the application:**
    ```bash
    ./mvnw spring-boot:run
    ```

The application will start on the default port **8080**.

### Run Unit Tests

To execute the unit tests and verify the business logic:

```bash
./mvnw test
