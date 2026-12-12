# ColdChain Storage Platform

## Overview

RESTful API for Ransa's ColdChain case: query cold rooms and register storage bookings.
Built with Java 27, Spring Boot 4.2.0, Spring Data JPA and MySQL, following Domain-Driven Design and CQRS.

| Method | Path                       | Description                |
|--------|----------------------------|----------------------------|
| GET    | `/api/v1/cold-rooms`       | List cold rooms            |
| POST   | `/api/v1/storage-bookings` | Register a storage booking |

Swagger UI: `http://localhost:8080/swagger-ui.html`

## Authorship

- Author: Student Full Name (u201621873)
- Repository: https://github.com/<organization>/<repository>

## Running

MySQL on `localhost:3306` (schema `coldchain_storage_os` is created automatically).
Set `DATABASE_USER` and `DATABASE_PASSWORD` if they differ from the defaults, then run `mvn spring-boot:run`.
