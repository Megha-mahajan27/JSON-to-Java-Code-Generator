# 🚀 JSON to Java Code Generator

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-4.2.0-brightgreen?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/Maven-Build-blue?style=for-the-badge&logo=apachemaven" />
  <img src="https://img.shields.io/badge/API-REST-purple?style=for-the-badge" />
</p>

<p align="center">
  **Convert JSON into Java POJO classes automatically!**
</p>

A Java backend project built with Spring Boot that generates Java source code from JSON input. It supports nested objects, arrays, data type detection, and Java naming validation.

---

## 🌟 Key Features

| Feature | Description |
|---|---|
| ⚡ JSON Conversion | Generate Java classes from JSON |
| 🏗️ Nested Objects | Generate separate classes for nested JSON objects |
| 📚 Array Support | Handle string, numeric and object arrays |
| 🔍 Type Detection | Automatically identify Java data types |
| 🛡️ Validation | Validate Java class, field and package names |
| 🔄 Getters & Setters | Generate standard Java accessors |
| 🧩 Null Handling | Handle null values and empty arrays |

## 🛠️ Technology Stack

- **Language:** Java 21
- **Framework:** Spring Boot
- **API:** Spring Web REST API
- **JSON Processing:** Jackson
- **Build Tool:** Maven
- **API Testing:** Postman

## 🔄 How It Works

1. Submit JSON input through the REST API.
2. Provide a Java class name and package name.
3. The application analyzes the JSON structure.
4. Java data types and nested classes are generated.
5. The API returns the generated Java source code.

## 📸 Project Screenshots

Add your actual Postman screenshots inside the `screenshots` folder using these filenames.

### 1. Basic JSON to Java Conversion

![Basic JSON Generation](screenshots/basic-json-generation.png)

### 2. Nested JSON Object Generation

![Nested JSON Generation](screenshots/nested-json-generation.png)

### 3. Array of Objects Generation

![Array of Objects](screenshots/array-of-objects.png)

### 4. Input Validation

![Validation Error](screenshots/validation-error.png)

### 5. Deep Nested JSON Generation

![Deep Nested JSON](screenshots/deep-nested-json.png)

## 🔗 REST API

**Endpoint:** `POST http://localhost:8090/api/json/generate`

**Sample Request:**

```json
{
  "className": "Student",
  "packageName": "com.generated",
  "json": {
    "name": "Megha",
    "age": 22,
    "skills": ["Java", "Spring Boot", "SQL"]
  }
}
```

## ▶️ Run the Project

**Clone the repository:**

```bash
git clone https://github.com/Megha-mahajan27/JSON-to-Java-Code-Generator.git
```

**Navigate to the project:**

```bash
cd JSON-to-Java-Code-Generator
```

**Run using Maven:**

```bash
mvn spring-boot:run
```

The application starts at `http://localhost:8090`.

## 🧪 Testing

The following scenarios have been tested using Postman:

- Basic JSON conversion
- Nested JSON objects
- Arrays of objects
- Empty arrays
- Null values
- Numeric and boolean values
- Invalid Java identifiers
- Invalid package names
- Deeply nested JSON structures

## 🎯 Project Goal

To reduce repetitive Java model creation by automatically generating structured Java classes from JSON data through a REST API.

---

<p align="center">
  **Built with Java ❤️ and Spring Boot**
</p>
