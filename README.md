# AdoptAPet Backend

Backend desarrollado en Spring Boot para la aplicacion movil AdoptAPet.

## Tecnologias utilizadas

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- PostgreSQL
- Maven

## Estructura del proyecto

```
src/main/java/com/duocuc/adoptapet/
├── config/              # Configuraciones (CORS, manejo de errores)
├── controller/          # Controladores REST
├── dto/                 # DTOs para transferencia de datos
├── model/               # Entidades JPA
├── repository/          # Repositorios de datos
├── service/             # Logica de negocio
└── AdoptaPetApplication.java
```

## Configuracion de base de datos

### Desarrollo local

1. Instalar PostgreSQL
2. Crear base de datos:
```sql
CREATE DATABASE adoptapet_db;
```

3. Configurar credenciales en `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/adoptapet_db
spring.datasource.username=postgres
spring.datasource.password=tu_password
```

### Produccion (Render/Railway)

La aplicacion usa la variable de entorno `DATABASE_URL` automaticamente.

## Endpoints disponibles

### Mascotas

| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| GET | /api/mascotas | Obtener todas las mascotas |
| GET | /api/mascotas/{id} | Obtener mascota por ID |
| GET | /api/mascotas/favoritos | Obtener mascotas favoritas |
| GET | /api/mascotas/especie/{especie} | Obtener por especie |
| GET | /api/mascotas/buscar?nombre={nombre} | Buscar por nombre |
| POST | /api/mascotas | Crear nueva mascota |
| PUT | /api/mascotas/{id} | Actualizar mascota |
| PUT | /api/mascotas/{id}/favorito | Cambiar estado favorito |
| DELETE | /api/mascotas/{id} | Eliminar mascota |

## Ejecutar el proyecto

### Desarrollo local

```bash
mvn spring-boot:run
```

La aplicacion estara disponible en `http://localhost:8080`

### Compilar JAR

```bash
mvn clean package
java -jar target/adoptapet-backend-1.0.0.jar
```

## Despliegue en Render

1. Crear cuenta en Render.com
2. Crear nuevo Web Service desde repositorio GitHub
3. Configurar:
   - Build Command: `mvn clean package`
   - Start Command: `java -jar target/adoptapet-backend-1.0.0.jar`
   - Environment: `SPRING_PROFILES_ACTIVE=prod`
4. Agregar base de datos PostgreSQL en Render
5. Conectar la variable de entorno `DATABASE_URL`

## Ejemplo de peticion

### Crear mascota

```bash
curl -X POST http://localhost:8080/api/mascotas \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Max",
    "especie": "Perro",
    "raza": "Labrador",
    "edad": 3,
    "descripcion": "Perro amigable y jugueton",
    "imagenUrl": "https://ejemplo.com/imagen.jpg",
    "esFavorito": false
  }'
```

### Obtener todas las mascotas

```bash
curl http://localhost:8080/api/mascotas
```

## Autores

- Michelle Diaz
- Kevin Morales
- Veronica Verde

Proyecto desarrollado para la asignatura DSY1105 - DuocUC 2025
