# DoctorYa

API REST en Spring Boot para agendamiento de citas medicas.

## Requisitos

- Java 25
- Docker Desktop (encendido)
- IntelliJ IDEA

## Configuracion

Copiar `.env_example` como `.env` en la raiz del proyecto y poner los valores reales:

```
DB_HOST=localhost
DB_PORT=3310
DB_USERNAME=root
DB_PASSWORD=admin123
DB_DATABASE=doctorya
```

El archivo `.env` no se sube al repositorio.

## Levantar todo con Docker

Levanta la base de datos y la API:

```
docker compose up -d --build
```

La API puede reiniciarse algunas veces mientras MySQL arranca y crea las tablas. Es normal.

## Trabajar desde IntelliJ

1. Levantar solo la base de datos:

   ```
   docker compose up -d mysql
   ```

2. Abrir el archivo `pom.xml` en IntelliJ como proyecto.
3. Ejecutar la clase `DoctoryaApplication`. La conexion se toma del archivo `.env`.

## Comprobar que la API esta arriba

```
GET http://localhost:8080/api/saludo
```

Debe responder `Hola mundo`.

## URL

- API: http://localhost:8080/api
- Swagger: http://localhost:8080/api/swagger-ui/index.html

## Apagar y encender

```
docker compose stop
docker compose start
```

Los datos se conservan en el volumen `datos_doctorya`.

## Reiniciar la base desde cero

Borra los contenedores y el volumen, y vuelve a crear las tablas con `schema-doctorya.sql`:

```
docker compose down -v
docker compose up -d --build
```

## Errores comunes

- **Puerto 3310 u 8080 ocupado**: otro programa o contenedor esta usando el puerto. Detenerlo (`docker ps` para ver cual).
- **Los cambios en schema-doctorya.sql no se ven**: el script solo se ejecuta cuando la base esta vacia (primer arranque). Para aplicarlos hay que reiniciar la base desde cero con `docker compose down -v`.
