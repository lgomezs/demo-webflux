# Despliegue del proyecto Spring Boot en Docker

## Requisitos
- Docker instalado
- Maven instalado (o usar el wrapper `mvnw`)

## Pasos para compilar y desplegar

1. **Dar permisos al wrapper de Maven (si es necesario):**
   ```bash
   chmod +x mvnw
   ```

2. **Compilar el proyecto:**
   ```bash
   ./mvnw clean package -DskipTests
   ```
   Esto generará el archivo `target/example-0.0.1-SNAPSHOT.jar`.

3. **Construir la imagen Docker:**
   ```bash
   docker build -t example-app . -> latest
   docker build -t app-xample:0.1 . -> tag
   ```
   docker inspect postgres-container
   docker network ls
 
4. **Ejecutar el contenedor Docker:**
   ```bash
   docker run -p 8080:8080 app-xample:0.1
   docker run --network <NAME_NETWORK> -p 8080:8080 app-xample:0.1
   ```
   El servicio estará disponible en `http://localhost:8080`.

## Personalización
- Puedes modificar el puerto en el archivo `Dockerfile` y en el comando `docker run`.
- Para variables de entorno, usa la opción `-e` en el comando `docker run`.

## Notas
- Si usas una base de datos externa, asegúrate de que la configuración en `application.properties` sea accesible desde el contenedor.
- Para persistencia de datos, considera usar volúmenes de Docker.
