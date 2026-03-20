# 🚀 Project: Student Management System (Ultimate CRUD)
- Repo Name: spring-boot-ultimate-mapping-crud

- Goal: Build a production-ready API that demonstrates deep mastery of 3-tier architecture, data persistence, and complex object mapping using ModelMapper.

## 🏆 The Final Boss: Sub-Challenges

### Challenge 11: The Persistent Domain (Entity & Value Object)
- Objective: Build a robust data model using JPA.

- Requirements: 
  - Create a StudentEntity with an auto-incrementing @Id. 
  - Use the @Embedded annotation for an Address Value Object containing street, city, and district.

- Hint: Ensure you are using jakarta.persistence.* imports and provide a protected @NoArgsConstructor for Hibernate compatibility.

- Warning: Verify your @GeneratedValue(strategy = GenerationType.IDENTITY) matches your H2 Dialect settings to ensure IDs increment correctly.

### Challenge 12: The Dual-DTO Strategy (Input vs. Output)
- Objective: Separate your data contracts for requests and responses.

- Requirements: 
  - StudentResponseDTO: A "flat" object containing addressCity and fullName.

  - StudentRequestDTO: Used specifically for creating or updating students.

- Hint: The fullName field in the DTO should be derived from firstName and lastName in the Entity.

### Challenge 13: Strict Mapping & Complex TypeMap
- Objective: Master ModelMapper at an expert level using the STRICT strategy.

- Requirements: Configure your ModelMapper bean to use MatchingStrategies.STRICT. Explicitly define a TypeMap to:

  - Concatenate firstName + lastName -> fullName.

  - Map the nested address.city -> addressCity.

  - Skip the internalNote field so it is never leaked to the Client.

- Warning: When concatenating strings in a TypeMap, handle potential null values to avoid strings like "John null" or "null Smith".

### Challenge 14: The Full CRUD Lifecycle
- Objective: Implement the four basic operations (Create, Read, Update, Delete).

- Requirements:

    - POST /students: Receive a RequestDTO, map it to an Entity, and save it to the DB.

    - GET /students/{id}: Fetch the Entity and map it to a ResponseDTO.

    - PUT /students/{id}: Update existing records.

    - DELETE /students/{id}: Remove a student from the system.

- Hint: For updates, use modelMapper.map(requestDto, existingEntity) to merge changes quickly into the persistent object.

### Challenge 15: Global Exception Watcher
- Objective: Handle errors like a pro.

- Requirements: 
  - If a student is not found, throw a custom ResourceNotFoundException. 
  - Use a @RestControllerAdvice class to catch this exception and return a clean JSON error response with a 404 Not Found status code.

## 🛠 Tech Stack Requirements
- Java 17/21

- Spring Boot 3.x (Web, Data JPA)

- H2 Database (In-memory)

- Lombok

- ModelMapper 3.2.0