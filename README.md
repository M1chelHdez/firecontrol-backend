# FireControl Backend 0.3.1

Backend corregido y preparado para pruebas manuales de FireControl. Arquitectura de **monolito modular** con Java 17, Spring Boot, PostgreSQL, Spring Data JPA, Flyway, Spring Security y OpenAPI.

## Paquetes principales

```text
com.firecontrol
├── configuracion       # Seguridad temporal, OpenAPI y estado de la aplicación
├── compartido          # Excepciones y respuestas de error reutilizables
├── usuarios            # Entidad y repositorio base de usuarios (sin API pública todavía)
├── clientes
│   ├── controlador     # Controladores REST
│   ├── entidad         # Entidades JPA
│   ├── repositorio     # Repositorios Spring Data
│   └── servicio        # Lógica de negocio
├── sucursales          # Sucursales asociadas a clientes (controlador/entidad/repositorio/servicio)
├── areas               # Áreas dentro de sucursales (controlador/entidad/repositorio/servicio)
├── proveedores         # Proveedores (controlador/entidad/repositorio/servicio)
├── extintores          # Ficha individual y ciclo de vida (controlador/entidad/repositorio/servicio)
├── inspecciones        # Inspecciones y checklist (controlador/entidad/repositorio/servicio)
├── mantenimientos      # Órdenes/servicios (controlador/entidad/repositorio/servicio)
├── detallesmantenimiento # Extintores incluidos (controlador/entidad/repositorio/servicio)
├── productos           # Catálogo e inventario (controlador/entidad/repositorio/servicio)
├── movimientos         # Entradas/salidas (controlador/entidad/repositorio/servicio)
├── historial           # Historial de cambios de estado
├── notificaciones      # Registro básico de notificaciones
├── dashboard           # Indicadores generales
└── reportes             # Consultas de vencimientos y stock bajo
```

`salud` se retiró como paquete independiente. El estado técnico de la API está en `configuracion` (`GET /api/v1/sistema/estado`) y Actuator expone `/actuator/health`. `comun` se renombró a `compartido`.

## Requisitos

- JDK 17
- Maven 3.9+
- Docker Desktop (Windows) o Docker Engine
- Git

## Ejecutar localmente

1. Descomprime el proyecto y abre la carpeta raíz en IntelliJ IDEA o VS Code.
2. Opcional: copia `.env.example` a `.env`. Docker Compose lee ese archivo automáticamente.
3. Inicia PostgreSQL:

```bash
docker compose up -d postgres
```

4. Ejecuta el backend:

```bash
mvn spring-boot:run
```

Flyway crea las tablas automáticamente al iniciar. Hibernate valida el esquema existente.

## Acceso y documentación

- Swagger: http://localhost:8080/swagger-ui/index.html
- OpenAPI: http://localhost:8080/v3/api-docs
- Estado técnico: http://localhost:8080/api/v1/sistema/estado
- Actuator: http://localhost:8080/actuator/health

Autenticación temporal HTTP Basic:
- Usuario: `admin`
- Contraseña: `FireControl_Local_2026!`

Estas credenciales son exclusivamente locales. Antes de publicar en Internet se debe implementar autenticación persistente con contraseñas BCrypt, JWT, gestión de usuarios y autorización por roles/permisos. El módulo `usuarios` proporciona la estructura inicial de persistencia, pero todavía no expone endpoints de administración para evitar devolver accidentalmente hashes de contraseñas. El login usa un usuario en memoria.

## Endpoints principales

| Módulo | Base URL | Operaciones |
|---|---|---|
| Clientes | `/api/v1/clientes` | GET, GET/{id}, POST, PUT/{id}, DELETE/{id} |
| Proveedores | `/api/v1/proveedores` | CRUD |
| Sucursales | `/api/v1/sucursales` | CRUD |
| Áreas | `/api/v1/areas` | CRUD |
| Extintores | `/api/v1/extintores` | CRUD |
| Inspecciones | `/api/v1/inspecciones` | CRUD |
| Mantenimientos | `/api/v1/mantenimientos` | CRUD |
| Detalles de mantenimiento | `/api/v1/detalles-mantenimiento` | CRUD |
| Productos | `/api/v1/productos` | CRUD |
| Movimientos de inventario | `/api/v1/movimientos-inventario` | GET, POST |
| Historial | `/api/v1/historial-extintores/{extintorId}` | GET; POST para registrar evento |
| Notificaciones | `/api/v1/notificaciones` | GET, POST, PATCH/{id}/leida |
| Dashboard | `/api/v1/dashboard` | GET |
| Reportes | `/api/v1/reportes/vencimientos`, `/api/v1/reportes/stock-bajo` | GET |

Las operaciones CRUD aceptan y devuelven JSON con los nombres de propiedades Java en camelCase. Las rutas de consulta, actualización y eliminación por ID usan `/{id}`. Los cuerpos de ejemplo de Postman corresponden a los campos de las entidades actuales. Esta versión todavía no utiliza DTOs separados: antes de conectar el frontend conviene incorporarlos junto con paginación, filtros, borrado lógico y validaciones de reglas de negocio.

## Ejemplo de registro de cliente

```bash
curl -u admin:FireControl_Local_2026! -X POST http://localhost:8080/api/v1/clientes   -H "Content-Type: application/json"   -d '{"nombre":"Cliente Demo","rfc":"XAXX010101000","correo":"demo@ejemplo.com","telefono":"2281234567","direccion":"Xalapa, Veracruz","activo":true}'
```

## Ejemplo de registro de extintor

```json
{
  "codigo": "EXT-000001",
  "numeroSerie": "SERIE-001",
  "tipo": "PQS",
  "capacidadKg": 6.00,
  "marca": "Marca demo",
  "anioFabricacion": 2024,
  "clienteId": 1,
  "sucursalId": 1,
  "areaId": 1,
  "fechaAlta": "2026-12-01",
  "ultimaInspeccion": null,
  "ultimaRecarga": null,
  "proximaRecarga": "2027-12-01",
  "estado": "OPERATIVO",
  "codigoQr": "FC-EXT-000001",
  "activo": true
}
```

## Inventario

Para ajustar existencias no se recomienda editar `stockActual` directamente. Registra entradas/salidas en `/api/v1/movimientos-inventario`. Tipos permitidos: `ENTRADA` y `SALIDA`. El servicio valida cantidad positiva y evita salidas mayores al stock disponible.

Ejemplo:

```json
{
  "productoId": 1,
  "tipo": "ENTRADA",
  "cantidad": 10,
  "motivo": "Compra inicial",
  "referencia": "OC-0001",
  "usuario": "admin"
}
```

## Pruebas manuales con Postman

En la carpeta `postman` se incluye la colección `FireControl.postman_collection.json`. Importa también el entorno `FireControl-Local.postman_environment.json` que se entrega en el paquete complementario. Ejecuta las carpetas numeradas del 01 al 13 en orden: la colección guarda los IDs generados para utilizarlos en las solicitudes dependientes. La carpeta 99 contiene eliminaciones opcionales y no debe ejecutarse durante el flujo normal.

Los scripts de Postman únicamente guardan IDs de las respuestas; no contienen aserciones ni ejecutan pruebas automatizadas. El proyecto no incluye pruebas unitarias, H2 ni Testcontainers. La validación de CI compila y empaqueta el backend sin ejecutar pruebas.

Para verificar manualmente el estado: `GET /actuator/health`, después `GET /api/v1/sistema/estado` y finalmente los recursos en Swagger.

Detener backend: `Ctrl + C`.

Detener PostgreSQL sin borrar información:

```bash
docker compose stop postgres
```

Detener y eliminar el contenedor (el volumen persiste):

```bash
docker compose down
```

No ejecutes `docker compose down -v` salvo que quieras borrar también los datos de la base.

## Estado del alcance

Incluido en esta base: clientes, sucursales, áreas, proveedores, catálogo de extintores, inspecciones, mantenimientos, detalle por extintor, productos/consumibles, movimientos de almacén, usuarios como entidad, historial de estados, registro básico de notificaciones, dashboard y reportes básicos.

Pendiente de reglas reales con Jairo: pasos exactos de recolección/recepción/taller/recarga/entrega; transiciones permitidas; checklist oficial; consumo automático de materiales al realizar mantenimiento; fotos, firmas y documentos; envío automático de alertas/notificaciones; QR imprimible; portal de cliente; cotizaciones y compras. No se fijan esos procesos como definitivos hasta validarlos con la operación real.

## Git

```bash
git init
git add .
git commit -m "feat: ampliar estructura modular inicial de FireControl"
git branch -M main
git remote add origin https://github.com/USUARIO/firecontrol-backend.git
git push -u origin main
```

Para trabajar en equipo, crear `develop` y ramas `feature/nombre-modulo`. Sustituye la URL por la del repositorio real.
