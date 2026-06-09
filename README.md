## API REST de Gestión de Libros

Esta es una **API REST básica** desarrollada en **Java** y utilizando el framework **Spring Boot**. El objetivo principal de este proyecto es servir como demostración de mis habilidades y conocimientos técnicos en el desarrollo backend como estudiante de Desarrollo de Aplicaciones Multiplataforma (DAM).

La API simula un sistema de gestión interna para una biblioteca, permitiendo realizar operaciones CRUD completas sobre un catálogo de libros.

---

## Tecnologías y herramientas empleadas

* **Lenguaje:** Java 21
* **Framework:** Spring Boot 3.2.4
* **Gestión de Dependencias:** Maven
* **Persistencia de Datos:** Spring Data JPA / Hibernate
* **Base de Datos:** MySQL (ejecutada localmente a través de **XAMPP**)
* **Documentación Interactiva:** Swagger / OpenAPI (`springdoc-openapi`)
* **Entorno de Desarrollo (IDE):** Eclipse

---

## Arquitectura del proyecto

El código se ha organizado siguiendo un **diseño en capas**, lo que garantiza una separación clara de responsabilidades. Facilita el mantenimiento y la posible escalabilidad del proyecto:

1.  **model (Entidad):** Representa la tabla `libros` en MySQL. Para el "mapeo" de la base de datos utilizo las anotaciones de JPA (`@Entity`). 
2.  **repository (Acceso a Datos):** Interfaz que extiende de `JpaRepository` para gestionar la comunicación directa con la base de datos sin necesidad de escribir SQL manualmente.
3.  **service (Lógica de Negocio):** Capa intermedia que procesa las reglas de negocio de la aplicación antes de persistir o devolver los datos, aislando el controlador del repositorio.
4.  **controller (Capa REST):** Expone los endpoints de la API, recibe peticiones HTTP (JSON) y gestiona las respuestas utilizando `ResponseEntity` para manejar los códigos de estado HTTP (como 204 No Content o 404 Not Found).

---

## Endpoints de la API

La API cuenta con los siguientes endpoints bajo la ruta base `/api/libros`:

| **GET** | `/api/libros` | Obtiene la lista completa de libros.
| **GET** | `/api/libros/{id}` | Devuelve un libro específico por su ID.
| **POST** | `/api/libros` | Registra un nuevo libro en la base de datos.
| **PUT** | `/api/libros/{id}` | Modifica los datos de un libro filtrado por su ID.
| **DELETE** | `/api/libros/{id}` | Elimina un libro filtrado por su ID.

### Requisitos previos para probarlo en tu entorno local:

1. Tener **XAMPP** activo.
2. Acceder a MySQL a través de http://localhost/phpmyadmin y crear una base de datos vacía llamada exactamente `biblioteca_db`. 
3. Disponer de **Java 17 o superior** y un IDE con soporte para **Maven**.

Una vez hecho esto, clona el repositorio en local y ejecútalo en tu IDE. Si usas Eclipse, ejecuta el proyecto -> Run as -> **Spring Boot App**

Una de las ventajas de este proyecto es que incluye `Swagger UI`, lo que  permite probar todos los endpoints en tiempo real desde el navegador de manera visual. Los cambios realizados se verán en la base de datos. 

`Pruebas con Swagger` -> http://localhost:8080/swagger-ui/index.html 