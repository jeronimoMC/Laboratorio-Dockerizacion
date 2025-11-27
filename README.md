# CRUD Videojuegos - Spring Boot + MySQL + Docker

Aplicación CRUD (Create, Read, Update, Delete) para gestión de videojuegos desarrollada con Spring Boot, MySQL y Docker.

## 🚀 Características

- ✅ CRUD completo de videojuegos
- ✅ API REST con validaciones
- ✅ Base de datos MySQL
- ✅ Dockerizado con Docker Compose
- ✅ Búsquedas por título, género y plataforma
- ✅ Manejo de excepciones global

## 📋 Requisitos

- Java JDK 23 (versión requerida)
- Maven 3.6+
- Docker Desktop o Docker Engine
- Docker Compose

## 🏗️ Estructura del Proyecto

```
crud-videojuegos/
├── src/
│   └── main/
│       ├── java/com/videojuegos/
│       │   ├── model/          # Entidades JPA
│       │   ├── repository/     # Repositorios Spring Data
│       │   ├── service/        # Lógica de negocio
│       │   └── controller/     # Controladores REST
│       └── resources/
│           ├── application.properties
│           └── application-docker.properties
├── pom.xml
├── Dockerfile
├── docker-compose.yml
└── README.md
```

## 🚀 Inicio Rápido

### Opción 1: Con Docker (Recomendado)

```bash
# 1. Construir las imágenes
docker-compose build

# 2. Iniciar los contenedores
docker-compose up -d

# 3. Ver logs
docker-compose logs -f spring-app
```

La aplicación estará disponible en: http://localhost:8080

### Opción 2: Local (sin Docker)

1. Asegúrate de tener MySQL corriendo en `localhost:3306`
2. Crea la base de datos: `CREATE DATABASE videojuegos_db;`
3. Ejecuta:
```bash
mvn spring-boot:run
```

## 📡 Endpoints de la API

Base URL: `http://localhost:8080/api/videojuegos`

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/videojuegos` | Obtener todos los videojuegos |
| GET | `/api/videojuegos/{id}` | Obtener videojuego por ID |
| POST | `/api/videojuegos` | Crear nuevo videojuego |
| PUT | `/api/videojuegos/{id}` | Actualizar videojuego |
| DELETE | `/api/videojuegos/{id}` | Eliminar videojuego |
| GET | `/api/videojuegos/buscar/titulo?titulo={titulo}` | Buscar por título |
| GET | `/api/videojuegos/buscar/genero?genero={genero}` | Buscar por género |
| GET | `/api/videojuegos/buscar/plataforma?plataforma={plataforma}` | Buscar por plataforma |

## 📝 Ejemplo de Uso

### Crear un Videojuego

```bash
curl -X POST http://localhost:8080/api/videojuegos \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "The Legend of Zelda: Breath of the Wild",
    "genero": "Aventura",
    "plataforma": "Nintendo Switch",
    "precio": 59.99,
    "fechaLanzamiento": "2017-03-03",
    "stock": 50
  }'
```

### Obtener Todos los Videojuegos

```bash
curl http://localhost:8080/api/videojuegos
```

## 🐳 Comandos Docker Útiles

```bash
# Iniciar contenedores
docker-compose up -d

# Detener contenedores
docker-compose stop

# Detener y eliminar contenedores
docker-compose down

# Ver logs
docker-compose logs -f spring-app

# Reconstruir imágenes
docker-compose build --no-cache
```

## 📚 Versión

**Versión:** 1.0.0  
**Java:** 23  
**Spring Boot:** 3.3.2

## 🛠️ Tecnologías Utilizadas

- **Java 23**: Lenguaje de programación
- **Spring Boot 3.3.2**: Framework Java
- **Spring Data JPA**: Persistencia de datos
- **MySQL 8.0**: Base de datos relacional
- **Docker**: Contenedorización
- **Docker Compose**: Orquestación de contenedores
- **Maven**: Gestión de dependencias

## 📄 Licencia

Este proyecto es de código abierto y está disponible para uso educativo.

