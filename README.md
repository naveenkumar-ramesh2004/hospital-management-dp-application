# 🏥 Hospital Management System — Spring Boot Backend

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![Lombok](https://img.shields.io/badge/Lombok-BC4521?style=for-the-badge&logo=lombok&logoColor=white)

> My first hands-on **Spring Boot** backend project built to practice core concepts like **IoC, Dependency Injection, REST APIs, Spring Data JPA, Hibernate ORM, and MySQL integration** through a Hospital Management domain (`Doctor` & `Patient`).

---

## 📑 Table of Contents
- [🏗️ Application Architecture & Request Flow](#️-application-architecture--request-flow)
- [📂 Project Structure](#-project-structure)
- [🚀 API Endpoints](#-api-endpoints)
- [🧠 Core Concepts Learned (Interactive Notes)](#-core-concepts-learned-interactive-notes)
  - [1. Spring, Spring Boot & How It Runs](#1-spring-spring-boot--how-it-runs)
  - [2. IoC, Dependency Injection, Beans & Coupling](#2-ioc-dependency-injection-beans--coupling)
  - [3. Maven, Dependencies & Configuration](#3-maven-dependencies--configuration)
  - [4. Spring Web, MVC & REST Controller Layer](#4-spring-web-mvc--rest-controller-layer)
  - [5. ORM, JPA, Hibernate, MySQL & Repository Layer](#5-orm-jpa-hibernate-mysql--repository-layer)
  - [6. Lombok & Entity Best Practices](#6-lombok--entity-best-practices)
  - [7. Networking & Web Fundamentals](#7-networking--web-fundamentals)
- [⚙️ How to Run Locally](#️-how-to-run-locally)

---

## 🏗️ Application Architecture & Request Flow

```text
┌──────────┐    JSON Request     ┌──────────────┐    Calls     ┌──────────────┐
│  Client  │ ──────────────────► │  Controller  │ ───────────► │   Service    │
│(Postman/ │   (via Embedded     │ (@RestCont-  │              │  (@Service)  │
│ Browser) │   Tomcat + Jackson) │   roller)    │              │ Business     │
│          │ ◄────────────────── │              │ ◄─────────── │ Logic        │
└──────────┘    JSON Response    └──────────────┘              └──────┬───────┘
                                                                      │ Calls
                                                                      ▼
┌──────────┐   Binary Queries    ┌──────────────┐   SQL/ORM    ┌──────────────┐
│  MySQL   │ ◄─────────────────► │ MySQL Driver │ ◄──────────► │  Repository  │
│ Database │    Table Results    │   (Bridge)   │  (Hibernate/ │(JpaRepository│
└──────────┘                     └──────────────┘     JPA)     └──────────────┘
```

---

## 📂 Project Structure

```text
src/main/java/com/naveen/hospital_management_dp_application/
├── HospitalManagementDpApplication.java   # Entry point (@SpringBootApplication)
├── contoller/
│   ├── DoctorController.java              # REST APIs for Doctor (/api/doctor)
│   └── PatientController.java             # REST APIs for Patient (/api/patient)
├── servies/
│   ├── DoctorService.java                 # Business logic & update checks for Doctor
│   └── PatientService.java                # Business logic for Patient
├── repository/
│   ├── DoctorRepository.java              # Extends JpaRepository<Doctor, Integer>
│   └── PatientRepository.java             # Extends JpaRepository<Patient, Integer>
└── model/
    ├── Doctor.java                        # Doctor JPA Entity
    └── Patient.java                       # Patient JPA Entity
```

---

## 🚀 API Endpoints

### 👨‍⚕️ Doctor APIs — Base URL: `/api/doctor`

| HTTP Method | Endpoint | Description | Input |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/doctor/save` | Add a new doctor | JSON Body (`Doctor`) |
| `GET` | `/api/doctor/all` | Fetch all doctors | — |
| `GET` | `/api/doctor/getById/{id}` | Fetch a specific doctor by ID | Path Variable (`id`) |
| `PUT` | `/api/doctor/update/{id}` | Update all fields of an existing doctor | Path Variable (`id`) + JSON Body |
| `PATCH` | `/api/doctor/update/specific/{id}` | Partially update only provided non-null fields | Path Variable (`id`) + JSON Body |
| `DELETE` | `/api/doctor/delete/{id}` | Delete a doctor by ID | Path Variable (`id`) |

### 🤒 Patient APIs — Base URL: `/api/patient`

| HTTP Method | Endpoint | Description | Input |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/patient/save` | Add a new patient | JSON Body (`Patient`) |
| `GET` | `/api/patient/all` | Fetch all patients | — |

<details>
<summary>📌 <b>Sample JSON Payloads (Click to expand)</b></summary>

**Add / Update Doctor (`POST /api/doctor/save`)**
```json
{
  "id": 1,
  "name": "Dr. Arun",
  "specialization": "Cardiology",
  "phoneNo": 9876543210
}
```

**Add Patient (`POST /api/patient/save`)**
```json
{
  "id": 101,
  "name": "Karthik",
  "disease": "Fever"
}
```

</details>

---

## 🧠 Core Concepts Learned (Interactive Notes)

Click any section below to expand the concepts mastered while building this application.

<details open>
<summary><h3>1. Spring, Spring Boot & How It Runs</h3></summary>

* **Java ➔ Spring ➔ Spring Boot:**
  * **Spring** solves object management and loose coupling in Java, but traditional Spring requires heavy manual XML configuration for every bean and setup.
  * **Spring Boot** builds on top of Spring to eliminate manual XML configuration through auto-configuration, starter dependencies, and an embedded web server.
* **What happens on `SpringApplication.run(...)`:**
  * Creates the **IoC Container (`ApplicationContext`)**, scans for Spring-managed components, creates and manages their objects (Beans), and starts the embedded Tomcat server.
* **`@SpringBootApplication` (3-in-1 Annotation):**
  * `@SpringBootConfiguration` — Marks the class as a configuration source.
  * `@EnableAutoConfiguration` — Automatically configures Spring based on dependencies present in `pom.xml`.
  * `@ComponentScan` — Scans packages to detect annotated classes (`@Component`, `@Service`, `@RestController`, etc.) and register them as Beans.
* **Meta-Annotations (`@Target` & `@Retention`):**
  * `@Target` — Defines **where** an annotation can be applied (class, method, field, etc.).
  * `@Retention` — Defines **how long** an annotation is retained (e.g., source, class, or runtime so Spring can read it while running).

</details>

<details>
<summary><h3>2. IoC, Dependency Injection, Beans & Coupling</h3></summary>

* **Inversion of Control (IoC):**
  * *Inversion* means turning control upside down — instead of the developer manually creating and managing objects, control is handed over to Spring.
  * IoC is a **concept**, and it is achieved through **Dependency Injection (DI)**.
* **How Spring Detects Beans (`@Component` Family):**
  * `@Component` is the core annotation behind `@Service`, `@Controller`, and `@RestController`. Marking a class tells Spring: *"Create and manage this class's object."*
  * `@Repository` is not mandatory when extending `JpaRepository` because Spring Data JPA automatically identifies it.
* **3 Ways to Perform Dependency Injection:**
  1. **Constructor Injection (Recommended):** Best practice. For a single constructor, `@Autowired` is not even needed — Spring injects dependencies automatically.
  2. **Setter Injection:** Acceptable alternative; requires `@Autowired`.
  3. **Field Injection:** Shorter syntax and requires `@Autowired`, but **should be avoided** in real projects.
* **Bean Scope:**
  * **Singleton Bean (Default):** Spring creates a single object instance and shares it across the entire project. *(Prototype scope — planned next!)*
* **Tight Coupling vs. Loose Coupling (Notification Example):**
  ```text
  ❌ Tight Coupling:
  Order ──► directly creates new SMSNotification() / new EmailNotification()
            (Hard to switch from SMS to Email without changing Order class)

  ✅ Loose Coupling:
  Order ──► depends on [Notification Interface] ◄── Spring DI injects implementation
                            ▲
              ┌─────────────┴─────────────┐
       SMSNotification             EmailNotification
  ```
  * **Handling Multiple Implementations:** If both `SMSNotification` and `EmailNotification` implement `Notification`, Spring cannot decide which bean to inject (`NoUniqueBeanDefinitionException`). This is resolved using **`@Primary`** (default choice) or **`@Qualifier`** (specify exact bean).

</details>

<details>
<summary><h3>3. Maven, Dependencies & Configuration</h3></summary>

* **Maven:** Manages dependencies and builds the project using `pom.xml`.
* **`pom.xml` vs `application.properties` — The Car Analogy 🚗:**
  * **`pom.xml`** = **Parts of the car** (Declares what components/dependencies the project needs).
  * **`application.properties`** = **Key & Fuel to run the car** (Tells Spring *where* the database is, credentials, Hibernate DDL settings, etc.).

| Dependency | Role in This Project |
| :--- | :--- |
| **Spring Web** (`spring-boot-starter-web`) | Provides Embedded **Tomcat** server, **Spring MVC**, and **Jackson** (JSON conversion). |
| **Spring Data JPA** (`spring-boot-starter-data-jpa`) | Provides **JPA** specifications, **Hibernate** ORM implementation, and `JpaRepository`. |
| **MySQL Driver** (`mysql-connector-j`) | Acts as the **bridge** between our Java application and the MySQL database. |
| **Lombok** (`lombok`) | Eliminates boilerplate getters, setters, constructors, and `toString()`. |

</details>

<details>
<summary><h3>4. Spring Web, MVC & REST Controller Layer</h3></summary>

* **Embedded Tomcat:** Acts as the web server inside Spring Boot. Without Tomcat, the application cannot listen for or handle incoming HTTP requests.
* **Jackson:** Converts Java objects ➔ **JSON** (so browsers/clients understand responses) and converts incoming **JSON** ➔ Java objects (`@RequestBody`).
* **`@RestController` = `@Controller` + `@ResponseBody`:**
  * `@Controller` handles incoming web/API requests.
  * `@ResponseBody` tells Spring to return the actual data/content directly in the HTTP response body. Without it, Spring assumes the returned String is a **view/file name** and searches for a file instead of sending data.
* **Request Mappings:**
  * **`@RequestMapping`:** Universal mapping (handles GET, POST, PUT, etc.) — best used at the **class level** (e.g., `@RequestMapping("/api/doctor")`).
  * **Method-Level Mappings:** Always use specific annotations (`@GetMapping`, `@PostMapping`, `@PutMapping`, `@PatchMapping`, `@DeleteMapping`) instead of generic `@RequestMapping`.
  * **Root URL & Duplicate Paths:** An empty path maps to the root URL. Every endpoint path + HTTP method must be unique — defining two methods with the same URL path throws an ambiguous mapping error at startup.
* **`@PathVariable` vs `@RequestParam`:**

| Feature | `@PathVariable` | `@RequestParam` |
| :--- | :--- | :--- |
| **URL Format** | `/api/doctor/getById/{id}` (Multiple: `/{id}/{name}`) | `/api/doctor?name=Arun&dept=Cardio` (`?` and `&`) |
| **Null / Optional** | Cannot pass `null` / omit value in path | Can be optional / accept `null` |
| **Matching Rule** | `{id}` in URL must match variable name | Matches query key name |
| **Best Used For** | Identifying a specific resource (e.g., by ID) | Searching and filtering data |

</details>

<details>
<summary><h3>5. ORM, JPA, Hibernate, MySQL & Repository Layer</h3></summary>

* **How Java Talks to MySQL:**
  * **ORM (Object-Relational Mapping):** The concept of translating Relational Database tables into Java Objects and vice versa.
  * **JPA (Jakarta Persistence API, formerly Java Persistence API):** Provides the standard **rules and interfaces** for ORM (renamed after transitioning from Oracle to the Eclipse Foundation).
  * **Hibernate:** The **implementation** that follows JPA rules — generates SQL queries and converts table results back into Java objects.
  * **MySQL Driver:** The **bridge** that sends Hibernate's queries in binary format (`0`s and `1`s) to MySQL and brings execution results back to Hibernate.

* **Model / Entity Annotations:**
  * `@Entity` — Class-level annotation mapping a Java class to a database table.
  * `@Table` — Customizes the table name (defaults to the class name if omitted).
  * `@Id` & `@GeneratedValue` — Marks the Primary Key and handles auto-increment generation.
  * `@Column` — Optional (fields become columns automatically). Supports:
    * `name` — Custom column name.
    * `nullable` — Default is `true`; set `false` to disallow `NULL`.
    * `unique` — Default is `false`; set `true` to enforce unique values (still allows `NULL`).
    * `length`, `insertable`, `updatable` — Controls column size and insert/update permissions.
  * `@Transient` — Keeps a field in Java only (e.g., temporary calculations); **not** created in the database table.

* **Hibernate Schema Modes (`spring.jpa.hibernate.ddl-auto`):**

| Mode | Behavior |
| :--- | :--- |
| `update` | Creates new tables/columns if missing, leaves existing columns untouched. *(Note: Renaming a field creates a new column, and adding `unique = true` to an existing column won't alter it automatically.)* |
| `create` | Drops existing tables and recreates fresh ones on every run (**existing data is lost**). |
| `create-drop` | Creates tables on startup and drops them automatically when the application shuts down. |
| `none` | Performs no automatic schema changes. |

* **`JpaRepository` Methods Used:**
  * `save()` — Used for **`POST`** (new record), **`PUT`** (full update after checking if ID exists), and **`PATCH`** (partial update with conditional null checks).
  * `findAll()` — Retrieves all rows from the table.
  * `deleteById()` — Deletes a specific row by primary key.
  * **`findById()` vs `getById()` / `getReferenceById()`:**
    * `getById()` directly returns a **proxy object** even if the ID doesn't exist, causing runtime errors when accessed.
    * **`findById()` (Preferred)** wraps the result safely in an **`Optional<T>`**, allowing clean handling with `.orElse(null)` when a record is missing.

</details>

<details>
<summary><h3>6. Lombok & Entity Best Practices</h3></summary>

* **`@Data`:** A shorthand annotation combining `@Getter`, `@Setter`, `@ToString`, `@EqualsAndHashCode`, and `@RequiredArgsConstructor`.
* **Why Avoid `@Data` / `@ToString` on `@Entity` Classes:**
  * When two entities/tables are linked together, calling `toString()` prints Entity A ➔ prints Entity B ➔ loops back to Entity A infinitely, causing a **`StackOverflowError`**.
  * **Best Practice:** Use explicit `@Getter` and `@Setter` on entities instead of `@Data`.
* **`@NoArgsConstructor` & `@AllArgsConstructor`:**
  * When creating an object from an API JSON request, the no-args constructor initializes the object with default values first, and setter methods populate only the fields provided in the request.

</details>

<details>
<summary><h3>7. Networking & Web Fundamentals</h3></summary>

* **OSI Model (7 Layers) vs. TCP/IP Model (4 Layers):** Studied the communication standards and the role of each layer (TCP/IP is predominantly used in practice).
* **HTTP vs. HTTPS:** HTTPS adds an encryption/security layer using **SSL / TLS**.
* **IP Address, Domain Name & DNS:** How human-readable domain names map to server IP addresses via the Domain Name System.
* **VPS (Virtual Private Server):** Basics of virtualized server hosting for deploying backend applications.

</details>

---

## ⚙️ How to Run Locally

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/naveenkumar-ramesh2004/hospital-management-dp-application.git](https://github.com/naveenkumar-ramesh2004/hospital-management-dp-application.git)
   ```
2. **Configure MySQL** in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```
3. **Run the application** via IntelliJ IDEA (`HospitalManagementDpApplication.java`) or Maven:
   ```bash
   mvn spring-boot:run
   ```
4. **Test the APIs** using Postman or your browser on `http://localhost:8080`.