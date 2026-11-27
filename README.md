# DoctorYa

API REST en Spring Boot para agendamiento de citas medicas.

## Requisitos

- Java 25
- Docker Desktop (encendido)
- IntelliJ IDEA

## Pasos para ejecutar

1. En la raiz del proyecto levantar la base de datos:

   ```
   docker compose up -d
   ```

2. Esperar unos 30 segundos mientras MySQL arranca y crea las tablas.
3. Abrir el archivo `pom.xml` en IntelliJ como proyecto.
4. Ejecutar la clase `DoctoryaApplication`.

## URL

- API: http://localhost:8080/api
- Swagger: http://localhost:8080/api/swagger-ui/index.html

## Conexion a la base de datos

| Dato | Valor |
|------|-------|
| Host | localhost |
| Puerto | 3310 |
| Base | doctorya |
| Usuario | root |
| Clave | admin123 |
| Contenedor | bd_doctorya |

## Apagar y encender la base

```
docker compose stop
docker compose start
```

Los datos se conservan en el volumen `datos_doctorya`.

## Reiniciar la base desde cero

Borra el contenedor y el volumen, y vuelve a crear las tablas con `schema-doctorya.sql`:

```
docker compose down -v
docker compose up -d
```

## Errores comunes

- **Puerto 3310 ocupado**: otro programa o contenedor esta usando el puerto. Detenerlo (`docker ps` para ver cual) o cambiar el puerto en `docker-compose.yml` y en `application.properties`.
- **El nombre de contenedor bd_doctorya ya esta en uso**: existe un contenedor creado fuera del compose. Borrarlo con `docker rm -f bd_doctorya` y volver a ejecutar `docker compose up -d`.
- **Los cambios en schema-doctorya.sql no se ven**: el script solo se ejecuta cuando la base esta vacia (primer arranque). Para aplicar cambios hay que reiniciar la base desde cero con `docker compose down -v` y `docker compose up -d`.
