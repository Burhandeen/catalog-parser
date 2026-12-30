# Book Catalog JSON Parser

## Overview

This project is a Java application developed to demonstrate how to read, parse, and process JSON data using the Jackson library.

The application reads a JSON file (`sample.json`) containing information about books stored inside a catalog object. It then maps the JSON data into corresponding Java classes and displays the details of each book in the console.

The project demonstrates the use of Java objects, collections, file handling, and JSON deserialization.

## Task Description

The objective of this task is to develop a Java application that processes a JSON file containing book records and prints the following attributes for each book:

- Book ID
- Author
- Title
- Genre
- Price
- Publish Date
- Description

## Technologies Used

- **Java:** Programming language used to develop the application.
- **Maven:** Dependency and project management.
- **Jackson:** Library used to deserialize JSON data into Java objects.

## Project Structure

```text
book-catalog/
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── Main.java
│       │   ├── Book.java
│       │   ├── Catalog.java
│       │   └── CatalogWrapper.java
│       │
│       └── resources/
│           └── sample.json
│
└── pom.xml
```

## How It Works

The application follows these steps:

1. Reads the `sample.json` file using Jackson's `ObjectMapper`.
2. Deserializes the JSON content into a `CatalogWrapper` Java object.
3. The `CatalogWrapper` class contains a `Catalog` object.
4. The `Catalog` class contains a list of `Book` objects.
5. A loop iterates through the list of books.
6. The application retrieves and prints each book's attributes to the console.

## JSON Structure

The input file contains a catalog object with an array of books.

Example:

```json
{
  "catalog": {
    "book": [
      {
        "id": "bk101",
        "author": "Gambardella, Matthew",
        "title": "XML Developer's Guide",
        "genre": "Computer",
        "price": 44.95,
        "publish_date": "2026-10-01",
        "description": "An in-depth look at creating applications with XML."
      }
    ]
  }
}
```

## Running the Application

### Prerequisites

- Java Development Kit (JDK) installed.
- Maven installed or Maven Wrapper available.
- An IDE such as IntelliJ IDEA or VS Code.

### Steps

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Navigate into the project directory:

```bash
cd book-catalog
```

3. Run the application through your IDE by executing the `Main.java` class.

Alternatively, compile the project using Maven:

```bash
mvn clean compile
```

## Expected Output

When the application runs successfully, it prints the details of the books contained in `sample.json`.

Example:

```text
Book ID: bk101
Author: Gambardella, Matthew
Title: XML Developer's Guide
Genre: Computer
Price: 44.95
Publish Date: 2026-10-01
Description: An in-depth look at creating applications with XML.
```

## Key Concepts Demonstrated

- Reading JSON files in Java.
- JSON deserialization using Jackson.
- Mapping JSON objects to Java classes.
- Working with Java objects and lists.
- Iterating through collections using a for-each loop.
- Organising Java applications into separate classes.

## Conclusion

This project demonstrates how structured JSON data can be processed in Java by mapping JSON objects to Java classes.
