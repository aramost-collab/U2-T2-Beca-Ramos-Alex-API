# API REST - Gestión de Becas Estudiantiles

API REST desarrollada con Spring Boot para la gestión integral de becas estudiantiles, implementando arquitectura en capas, persistencia en base de datos en memoria H2, validaciones de entrada, consultas especializadas y manejo global de excepciones.

## Autor
* **Estudiante:** Alex John Ramos Tenorio
* **Repositorio:** `U2-T2-Beca-Ramos-Alex`

## Requisitos Previos
* **Java JDK:** 21 o superior
* **Maven:** 3.9+ (o Maven Wrapper incluido `./mvnw` / `mvnw.cmd`)
* **IDE recomendado:** IntelliJ IDEA
* **Cliente HTTP:** Postman (para importar y probar la colección incluida)

## Configuración y Tecnologías
* **Framework:** Spring Boot 4.1.3
* **Módulos:** Spring Web, Spring Data JPA, Spring Validation
* **Base de datos:** H2 Database (en memoria, precargada automáticamente mediante `src/main/resources/data.sql` con 10 registros iniciales)
* **Arquitectura en 7 capas:** `model`, `repository`, `service`, `controller`, `component`, `dto`, `error`

### Parámetros principales (`application.properties`)
* **Puerto del servidor:** `8080`
* **Consola H2:** Habilitada en `http://localhost:8080/h2-console`
* **JDBC URL:** `jdbc:h2:mem:becasdb` (o la configurada en `application.properties`)

## Instrucciones de Ejecución
1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/](https://github.com/)<tu-usuario>/U2-T2-Beca-Ramos-Alex.git
   cd U2-T2-Beca-Ramos-Alex