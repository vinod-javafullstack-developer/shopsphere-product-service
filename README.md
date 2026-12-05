# ShopSphere - Product Service

## Project Overview

Product Service is a core microservice of the ShopSphere e-commerce application. It manages the product catalog, categories, subcategories, brands, product variants, inventory quantities, and product images.

The service provides REST APIs for product browsing and searching.

## Technology Stack

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- MySQL
- REST APIs
- Spring Cloud Eureka
- Spring Cloud API Gateway
- Maven
- Git and GitHub

## Key Features

- Product catalog management
- Category and subcategory management
- Brand management
- Product pricing and variants
- Product inventory management
- Product image management
- Keyword-based product search
- Service registration and discovery
- API Gateway integration

## Database Design

The Product Service manages the following entities:

- Category
- SubCategory
- Product
- Brand
- Size
- Image

Entity relationships are managed using JPA and Hibernate.

## Microservices Architecture

ShopSphere consists of the following components:

- Product Service
- Cart Service
- Order Service
- Payment Service
- Auth Service
- User Service
- API Gateway
- Eureka Server
- Angular Frontend

## Getting Started

### Prerequisites

- Java 17
- MySQL
- Maven or Maven Wrapper
- Eureka Server
- IntelliJ IDEA or Eclipse

### Clone Repository

```bash
git clone https://github.com/vinod-javafullstack-developer/shopsphere-product-service.git
```

### Configuration

Configure the MySQL database and Eureka Server connection in application.properties.

Use environment variables for sensitive credentials.

### Run Application

```bash
mvn spring-boot:run
```

## REST API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/v1/product/list/categories | Retrieve product categories |

## Related Microservices

- [Cart Service](https://github.com/vinod-javafullstack-developer/shopsphere-cart-service)
- [Order Service](https://github.com/vinod-javafullstack-developer/shopsphere-order-service)
- [Payment Service](https://github.com/vinod-javafullstack-developer/shopsphere-payment-service)
- [Auth Service](https://github.com/vinod-javafullstack-developer/shopsphere-auth-service)
- [User Service](https://github.com/vinod-javafullstack-developer/shopsphere-user-service)
- [API Gateway](https://github.com/vinod-javafullstack-developer/shopsphere-api-gateway)

## Author

Vinod Kumar Saroj

Java Full Stack Developer

## Project Purpose

This project demonstrates practical implementation of Java, Spring Boot, REST APIs, relational database design, and microservices architecture.
