# Gestion des étudiants

![CI](https://github.com/ilyassboulaid12/gestion-etudiants/actions/workflows/ci.yml/badge.svg)

API REST Spring Boot (Java 21) + PostgreSQL, déployée avec Docker Compose.

## Lancer

```bash
docker compose up --build -d
```

API : http://localhost:8080/api/etudiants
Interface : http://localhost:8080

## Tests

```bash
mvn test
```

- JUnit : couche d'accès aux données (H2)
- Cucumber : scénarios de l'API (`@api`)
- Selenium : scénarios de l'interface (`@ui`)