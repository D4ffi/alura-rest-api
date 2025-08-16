# ForumHub API

API REST para un sistema de foro desarrollado con Spring Boot 3 y Java 17.

## Descripción

Esta API permite gestionar un foro donde los usuarios pueden crear, consultar, actualizar y eliminar tópicos de discusión. Cada tópico está asociado a un curso y tiene un autor.

## Características

- **CRUD completo de tópicos**: Crear, listar, consultar, actualizar y eliminar tópicos
- **Autenticación JWT**: Seguridad mediante tokens JWT
- **Validaciones**: Validación de datos y reglas de negocio
- **Paginación**: Listado paginado de tópicos
- **Filtros de búsqueda**: Búsqueda por curso y año
- **Base de datos MySQL**: Persistencia con JPA/Hibernate

## Endpoints

### Autenticación
- `POST /login` - Iniciar sesión y obtener token JWT

### Tópicos (requieren autenticación)
- `POST /topicos` - Crear un nuevo tópico
- `GET /topicos` - Listar todos los tópicos (con paginación)
- `GET /topicos/{id}` - Obtener un tópico específico
- `PUT /topicos/{id}` - Actualizar un tópico
- `DELETE /topicos/{id}` - Eliminar un tópico

### Parámetros de consulta para listado
- `curso` - Filtrar por nombre del curso
- `year` - Filtrar por año de creación
- `page` - Número de página (por defecto: 0)
- `size` - Tamaño de página (por defecto: 10)
- `sort` - Campo de ordenamiento (por defecto: fechaCreacion)

## Tecnologías

- **Java 17**
- **Spring Boot 3.5.4**
- **Spring Security** - Autenticación y autorización
- **Spring Data JPA** - Acceso a datos
- **MySQL** - Base de datos
- **JWT** - Tokens de autenticación
- **Maven** - Gestión de dependencias
- **Lombok** - Reducción de código boilerplate

## Configuración

### Base de datos
Configurar en `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forumhub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

### JWT
```properties
jwt.secret=tu_clave_secreta
jwt.expiration=3600000
```

## Uso

### 1. Autenticación
```bash
POST /login
{
  "login": "usuario",
  "password": "contraseña"
}
```

### 2. Crear tópico
```bash
POST /topicos
Authorization: Bearer {token}
{
  "titulo": "Mi tópico",
  "mensaje": "Contenido del mensaje",
  "autorId": 1,
  "cursoId": 1
}
```

### 3. Listar tópicos
```bash
GET /topicos?page=0&size=10&curso=java&year=2024
Authorization: Bearer {token}
```

## Comandos

```bash
# Compilar
./mvnw clean compile

# Ejecutar
./mvnw spring-boot:run

# Ejecutar tests
./mvnw test

# Empaquetar
./mvnw clean package
```

## Reglas de negocio

- Todos los campos son obligatorios al crear/actualizar tópicos
- No se permiten tópicos duplicados (mismo título y mensaje)
- Solo usuarios autenticados pueden acceder a los endpoints de tópicos
- Los tokens JWT tienen una duración configurable