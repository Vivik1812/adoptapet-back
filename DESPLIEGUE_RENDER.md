# Guia de Despliegue en Render

Esta guia explica como desplegar el backend de AdoptAPet en Render.com

## Requisitos previos

- Cuenta en Render.com
- Cuenta en GitHub
- Repositorio con el codigo del backend

## Pasos para desplegar

### 1. Preparar el repositorio

Asegurate de que tu repositorio tenga estos archivos:
- pom.xml
- Dockerfile
- src/ (con todo el codigo fuente)

### 2. Crear base de datos PostgreSQL

1. Ir a https://dashboard.render.com
2. Click en "New +" → "PostgreSQL"
3. Configurar:
   - Name: adoptapet-db
   - Database: adoptapet_db
   - User: (generado automaticamente)
   - Region: Oregon (o el mas cercano)
   - Plan: Free
4. Click en "Create Database"
5. Guardar la "Internal Database URL" (la necesitaras despues)

### 3. Crear Web Service

1. En Render Dashboard, click en "New +" → "Web Service"
2. Conectar tu repositorio de GitHub
3. Configurar el servicio:
   - Name: adoptapet-backend
   - Environment: Docker
   - Region: Oregon (mismo que la DB)
   - Branch: main
   - Plan: Free

### 4. Configurar variables de entorno

En la seccion "Environment Variables", agregar:

```
SPRING_PROFILES_ACTIVE=prod
DATABASE_URL=<pegar-aqui-internal-database-url>
PORT=8080
```

### 5. Desplegar

1. Click en "Create Web Service"
2. Esperar a que compile (puede tardar 5-10 minutos)
3. Una vez desplegado, obtendras una URL como: https://adoptapet-backend.onrender.com

### 6. Verificar el despliegue

Probar los endpoints:

```bash
# Ver todas las mascotas
curl https://adoptapet-backend.onrender.com/api/mascotas

# Crear una mascota
curl -X POST https://adoptapet-backend.onrender.com/api/mascotas \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Max",
    "especie": "Perro",
    "raza": "Labrador",
    "edad": 3,
    "descripcion": "Test",
    "esFavorito": false
  }'
```

### 7. Actualizar la app Android

En tu app Android, cambiar la URL base en RetrofitClient.kt:

```kotlin
private const val BASE_URL = "https://adoptapet-backend.onrender.com/api/"
```

## Solución de problemas comunes

### Error: "Application failed to respond"

- Verificar que el puerto sea 8080
- Revisar los logs en Render Dashboard
- Verificar que DATABASE_URL este correctamente configurada

### Error de conexion a base de datos

- Usar "Internal Database URL" (no External)
- Verificar que la base de datos este en la misma region

### La aplicacion tarda en responder

- El plan Free de Render hiberna despues de 15 minutos sin uso
- La primera peticion puede tardar 30-60 segundos en despertar

## Comandos utiles

### Ver logs en tiempo real

En el dashboard de Render, ir a "Logs" para ver la salida de la aplicacion.

### Redesplegar manualmente

En el dashboard, click en "Manual Deploy" → "Deploy latest commit"

## Costos

- PostgreSQL Free: 90 dias gratis, luego $7/mes
- Web Service Free: 750 horas/mes gratis (suficiente para desarrollo)

## Alternativas a Render

Si prefieres otro servicio:
- Railway.app (similar a Render)
- Heroku (mas caro pero mas estable)
- Fly.io (buena opcion para proyectos pequeños)
