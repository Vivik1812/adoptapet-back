# Backend AdoptAPet - Resumen del Proyecto

## Estructura del proyecto completo

```
adoptapet-backend/
├── src/
│   ├── main/
│   │   ├── java/com/duocuc/adoptapet/
│   │   │   ├── config/
│   │   │   │   ├── CorsConfig.java                    # Configuracion CORS
│   │   │   │   └── GlobalExceptionHandler.java        # Manejo de errores
│   │   │   ├── controller/
│   │   │   │   └── MascotaController.java              # Endpoints REST
│   │   │   ├── dto/
│   │   │   │   └── MascotaDTO.java                     # DTO para peticiones
│   │   │   ├── model/
│   │   │   │   └── Mascota.java                        # Entidad JPA
│   │   │   ├── repository/
│   │   │   │   └── MascotaRepository.java              # Repositorio JPA
│   │   │   ├── service/
│   │   │   │   └── MascotaService.java                 # Logica de negocio
│   │   │   └── AdoptaPetApplication.java               # Clase principal
│   │   └── resources/
│   │       ├── application.properties                  # Config desarrollo
│   │       └── application-prod.properties             # Config produccion
│   └── test/
│       └── java/com/duocuc/adoptapet/
│           └── service/
│               └── MascotaServiceTest.java             # Tests unitarios
├── database_init.sql                                   # Script SQL inicial
├── Dockerfile                                          # Para despliegue
├── pom.xml                                             # Dependencias Maven
├── .gitignore                                          # Archivos ignorados
├── README.md                                           # Documentacion principal
├── INTEGRACION_ANDROID.md                             # Guia de integracion
└── DESPLIEGUE_RENDER.md                               # Guia de despliegue
```

## Endpoints implementados

### Mascotas

1. GET /api/mascotas - Obtener todas las mascotas
2. GET /api/mascotas/{id} - Obtener mascota por ID
3. GET /api/mascotas/favoritos - Obtener mascotas favoritas
4. GET /api/mascotas/especie/{especie} - Obtener por especie
5. GET /api/mascotas/buscar?nombre={nombre} - Buscar por nombre
6. POST /api/mascotas - Crear nueva mascota
7. PUT /api/mascotas/{id} - Actualizar mascota
8. PUT /api/mascotas/{id}/favorito - Toggle favorito
9. DELETE /api/mascotas/{id} - Eliminar mascota

## Caracteristicas implementadas

### Arquitectura

- Patron MVC (Model-View-Controller)
- Separacion de capas: Controller → Service → Repository
- DTOs para validacion de datos de entrada
- Manejo centralizado de excepciones

### Base de datos

- PostgreSQL con JPA/Hibernate
- Generacion automatica de tablas
- Timestamps automaticos (createdAt, updatedAt)
- Validaciones a nivel de base de datos

### Validaciones

- NotBlank para campos requeridos
- Min/Max para edad (0-30)
- Mensajes de error personalizados
- Validacion automatica en endpoints

### Seguridad y CORS

- CORS habilitado para peticiones desde cualquier origen
- Configuracion lista para produccion
- Manejo seguro de errores

### Testing

- Tests unitarios con JUnit 5 y Mockito
- Tests del Service con mocks
- Cobertura de operaciones CRUD principales

## Tecnologias utilizadas

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- PostgreSQL
- Maven
- Lombok
- JUnit 5 + Mockito

## Pasos siguientes

### 1. Desarrollo local

```bash
# Crear base de datos
createdb adoptapet_db

# Ejecutar el proyecto
mvn spring-boot:run

# Probar endpoints
curl http://localhost:8080/api/mascotas
```

### 2. Desplegar en Render

Seguir la guia en DESPLIEGUE_RENDER.md

### 3. Integrar con Android

Seguir la guia en INTEGRACION_ANDROID.md

## Mejoras opcionales

Si tienes tiempo, puedes agregar:

- Sistema de autenticacion con Spring Security
- Paginacion en listados
- Filtros avanzados
- Subida de imagenes a S3/Cloudinary
- Cache con Redis
- Documentacion automatica con Swagger/OpenAPI

## Notas importantes

1. Cambiar credenciales de base de datos en application.properties
2. Usar variables de entorno en produccion
3. El backend esta listo para conectarse con tu app Android
4. Los tests verifican la funcionalidad basica del servicio
5. CORS esta configurado para permitir todas las peticiones (ajustar en produccion si es necesario)

## Contacto

Proyecto desarrollado por:
- Michelle Diaz
- Kevin Morales
- Veronica Verde

DuocUC - DSY1105 - 2025
