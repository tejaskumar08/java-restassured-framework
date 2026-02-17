
# Rest Assured Framework (Skeleton)

This is a minimal, production-ready skeleton for a Rest Assured test automation framework, laid out per your structure. It includes:

- `common`: API constants, helpers, and utilities
- `config`: (placeholder) DB config interfaces/classes
- `connection`: A RequestSpecification factory for Rest Assured
- `dataprovider`: Sample TestNG data provider (CSV-backed)
- `model`: Request/Response POJOs
- `tests`: One working test (`UserService/GetAllUsersTest`) against a public API (reqres.in)

## Prerequisites
- Java 11+
- Maven 3.8+

## How to run
```bash
mvn clean test
```

The suite is configured via `testng.xml`.

## Configuration
- `src/main/resources/application.properties` controls the base URL and timeouts.

## Notes
- The Offers-related classes are scaffolded; plug in your real endpoints into `APIConstants` and `application.properties`.
- If you prefer a non-standard source root (e.g., `finesrc`), tell me and I'll switch the build to that layout.
