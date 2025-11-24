# 🔮 EPERSGeist – Backend Application
*This Java and Spring Boot backend project implements a layered architecture with REST APIs, structured domain logic, and multiple persistence models. Throughout its academic development, the system evolved by progressively integrating relational and non-relational databases, applying each technology based on the nature and requirements of the data. Built as part of the Persistence Strategies course at UNQ.*

*Below is a detailed description in Spanish.*

## 📚 Descripción del proyecto
Este repositorio reúne el proyecto final de la materia Estrategias de Persistencia de la Universidad Nacional de Quilmes (UNQ), desarrollado en equipo y de manera incremental a través de varias etapas, cada una dedicada a aplicar diferentes enfoques de almacenamiento y analizar sus implicancias técnicas.

La aplicación implementa un backend REST estructurado con una arquitectura en capas, que separa:

- Controladores REST
- Servicios y lógica de negocio
- DTOs y validaciones
- Repositorios, DAO y mappers
- Manejo centralizado de errores y excepciones

A nivel académico, el propósito fue explorar distintos modelos de persistencia —relacional, documental y basado en grafos— aplicando cada tecnología según la estructura y necesidades de los datos.

## 🗃 Integración de múltiples bases de datos
Cada motor cumple un rol específico dentro de la aplicación:

- **PostgreSQL** — Base principal para los datos estructurados del dominio, con integridad referencial, transacciones y relaciones claramente definidas.
- **Neo4j** — Utilizado para modelar y consultar redes de conexiones mediante una estructura de grafo, incluyendo los algoritmos *Shortest Path* y *Closeness Centrality*.
- **MongoDB** — Empleado para almacenar información flexible y de gran volumen, incluyendo datos con componentes geográficos para realizar consultas espaciales.
- **RavenDB** — Incorporado en la etapa final del proyecto como parte de un trabajo de investigación. Se utilizó para experimentar con un modelo documental orientado a versionado, utilizado para gestionar estados alternativos del sistema dentro de un espacio de simulación.

## 🛠 Tecnologías
- Java 21  
- Spring Boot 3.x  
- PostgreSQL (Spring Data JPA — Hibernate)  
- Neo4j (Spring Data Neo4j — requiere DBMS 5.23.0)
- MongoDB (Spring Data Mongo)  
- RavenDB (Java Client 5.4)  
- OpenAPI/Swagger
- JUnit 5

## 🚀 Cómo ejecutar
1. Clonar el repositorio
```bash
git clone https://github.com/confalonieri-melisa/epersgeist-backend-java
```
2. Preparar las bases de datos

Asegurarse de que PostgreSQL, MongoDB, Neo4j (v5.23.0) y RavenDB estén levantados y cuenten con una base llamada:
```
epersgeist
```
3. Ejecutar la aplicación

Correr la clase principal que levanta el servidor Spring Boot y conecta automáticamente con todas las bases configuradas:
```
EpersgeistApp
```
