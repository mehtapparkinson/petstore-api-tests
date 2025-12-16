# Pet Store API Test Automation

REST-Assured API test automation project for Pet Store API.

## Project Structure

```
petstore-api-tests/
├── pom.xml
├── README.md
└── src/
    └── test/
        ├── java/
        │   └── com/
        │       └── petstore/
        │           ├── base/
        │           │   └── BaseTest.java
        │           ├── model/
        │           │   └── Pet.java
        │           └── tests/
        │               └── PetApiTest.java
        └── resources/
            └── testng.xml
```

## Technologies

- Java 22
- Maven
- REST-Assured 6.0.0
- TestNG 7.11.0
- Jackson 3.0.3

## Test Scenarios

### Positive Tests

| # | Test | Method | Endpoint |
|---|------|--------|----------|
| 1 | Create new pet | POST | /pet |
| 2 | Get pet by ID | GET | /pet/{petId} |
| 3 | Update pet | PUT | /pet |
| 4 | Find pets by status | GET | /pet/findByStatus |
| 5 | Delete pet | DELETE | /pet/{petId} |

### Negative Tests

| # | Test | Method | Endpoint | Expected |
|---|------|--------|----------|----------|
| 6 | Get deleted pet | GET | /pet/{petId} | 404 |
| 7 | Get pet with invalid ID | GET | /pet/{petId} | 404 |
| 8 | Find pets by invalid status | GET | /pet/findByStatus | Empty list |

## Requirements

- Java 22+
- Maven 3.6+

## How to Run

```bash
mvn clean test
```

## API Documentation

https://petstore.swagger.io/

## Given-When-Then Pattern

All tests follow BDD pattern:

```java
given()
    .spec(requestSpec)
    .body(petObject)
.when()
    .post("/pet")
.then()
    .statusCode(200)
    .body("name", equalTo("Buddy"));
```