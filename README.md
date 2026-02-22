# Product JDBC Management System

A Java-based product management application using JDBC to interact with a PostgreSQL database. This project demonstrates CRUD operations and product filtering/sorting capabilities.

## Project Overview

This application provides a data access layer for managing product information in a PostgreSQL database. It follows the DAO (Data Access Object) design pattern to separate business logic from database operations.

## Features

### Implemented
- **Add Product**: Insert new products into the database
- **Find All Products**: Retrieve all products from the database
- **Product Entity**: Complete product model with attributes (id, name, price, brand, category, rating, discount percentage)

### Planned (Interface Defined)
- Find product by ID
- Find product by name
- Delete product by ID
- Sort products by price (ascending/descending)
- Sort products by discount (ascending/descending)
- Sort products by rating (ascending/descending)
- Filter products by name, brand, category
- Filter products by price range

## Technology Stack

- **Java**: 21
- **Database**: PostgreSQL
- **JDBC**: PostgreSQL JDBC Driver
- **Build Tool**: Maven
- **Architecture**: DAO Pattern

## Project Structure

```
Product_JDBC/
├── src/
│   └── main/
│       └── java/
│           └── org/example/
│               ├── dao/
│               │   ├── ProductDao.java          # DAO interface
│               │   └── ProductDaoImpl.java      # DAO implementation
│               ├── entity/
│               │   └── Product.java             # Product entity model
│               └── ui/
│                   └── UserInterface.java       # Main application entry point
└── pom.xml
```

## Database Configuration

The application connects to PostgreSQL with the following default settings:

- **Database**: demo
- **Host**: localhost
- **Port**: 5433
- **Username**: postgres
- **Password**: (empty - update in ProductDaoImpl.java)

### Database Schema

```sql
CREATE TABLE Product (
    id INT PRIMARY KEY,
    name VARCHAR(255),
    price DOUBLE PRECISION,
    brand VARCHAR(255),
    category VARCHAR(255),
    rating DOUBLE PRECISION,
    discountPercentage DOUBLE PRECISION
);
```

## Setup Instructions

1. **Prerequisites**
   - Java 21 or higher
   - PostgreSQL database
   - Maven

2. **Database Setup**
   - Create a PostgreSQL database named `demo`
   - Create the `Product` table using the schema above
   - Update database credentials in `ProductDaoImpl.java` if needed

3. **Build the Project**
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   ```bash
   mvn exec:java -Dexec.mainClass="org.example.ui.UserInterface"
   ```

## Usage Example

The `UserInterface` class demonstrates basic usage:

```java
ProductDao productDao = new ProductDaoImpl();

// Add products
productDao.addProduct(new Product(1, "iPhone 13", 70500, "Apple", "SmartPhone", 9.4, 4.5));

// Retrieve all products
List<Product> list = productDao.findAll();
list.forEach(p -> System.out.println(p));
```

## Product Entity

The Product class contains the following attributes:

- `id` (int): Unique product identifier
- `name` (String): Product name
- `price` (double): Product price
- `brand` (String): Product brand
- `category` (String): Product category
- `rating` (double): Product rating
- `discountPercentage` (double): Discount percentage

## Development Status

This is a work-in-progress project. Many methods in the `ProductDao` interface are defined but not yet implemented in `ProductDaoImpl`. Future development will include:

- Complete implementation of all DAO methods
- Error handling and validation
- Connection pooling
- Unit tests
- Configuration externalization

## Security Note

⚠️ **Important**: The database credentials are currently hardcoded in the source code. For production use, consider:
- Using environment variables
- Implementing a configuration file
- Using a connection pool library (e.g., HikariCP)
- Never committing credentials to version control

## License

This project is for educational purposes.
