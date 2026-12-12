# AgroFlow Platform

## Overview

RESTful API for Netafim's AgroFlow case: query water stations and register supply orders.
Built with Java 27, Spring Boot 4.2.0, Spring Data JPA and MySQL, following Domain-Driven Design and CQRS.

| Method | Path                     | Description             |
|--------|--------------------------|-------------------------|
| GET    | `/api/v1/water-stations` | List water stations     |
| POST   | `/api/v1/supply-orders`  | Register a supply order |

Swagger UI: `http://localhost:8080/swagger-ui.html`

## Authorship

- Author: Student Full Name (u201621873)
- Repository: https://github.com/<organization>/<repository>

## Running

MySQL on `localhost:3306` (schema `agroflow_irrigation_os` is created automatically).
Set `DATABASE_USER` and `DATABASE_PASSWORD` if they differ from the defaults, then run `mvn spring-boot:run`.
