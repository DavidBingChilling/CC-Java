# Medical API – Spring Boot 3 / Spring 6 / JPA / Security JWT / OpenAPI

Projet conforme au sujet « Projet JEE, Spring, Oracle » : API REST Spring Boot + base Oracle XE ou MariaDB (switch via configuration) + sécurité JWT + Swagger + tests.

## Prérequis
- Java 17+
- Maven 3.9+
- MariaDB **ou** Oracle XE

> Note Oracle : le driver JDBC Oracle (ojdbc) n’est pas toujours disponible via Maven Central.
> Si Maven ne le télécharge pas, installe-le localement (voir section Oracle).

## Lancer avec MariaDB (recommandé)
1. Créer une base et un utilisateur MariaDB.
2. Copier `src/main/resources/application-mariadb.yml` dans `application.yml` (ou activer le profil).
3. Lancer :

```bash
mvn clean spring-boot:run -Dspring-boot.run.profiles=mariadb
```

## Lancer avec Oracle XE
1. Créer un utilisateur Oracle et un schéma.
2. Activer le profil Oracle :

```bash
mvn clean spring-boot:run -Dspring-boot.run.profiles=oracle
```

### Si le driver ojdbc manque
Télécharge `ojdbc11.jar` depuis Oracle, puis :

```bash
mvn install:install-file -Dfile=ojdbc11.jar -DgroupId=com.oracle.database.jdbc -DartifactId=ojdbc11 -Dversion=23.3.0.23.09 -Dpackaging=jar
```

## Swagger
- UI : `/swagger-ui.html`
- OpenAPI JSON : `/v3/api-docs`

## Authentification
- `POST /api/auth/login` avec `{ "username": "...", "password": "..." }`
- Le token JWT est à mettre dans `Authorization: Bearer <token>`

### Comptes de démo (seed)
- admin / admin123 (ROLE_ADMIN)
- user / user123 (ROLE_USER)

## Tests
```bash
mvn test
```

## SonarQube (optionnel)
Un `sonar-project.properties` est fourni à la racine.
