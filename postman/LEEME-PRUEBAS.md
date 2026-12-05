# FireControl 0.3.1 - Postman

1. Importa la colección `FireControl.postman_collection.json`.
2. Importa y selecciona el entorno `FireControl-Local.postman_environment.json`.
3. Inicia PostgreSQL y el backend según el README del proyecto.
4. Ejecuta las carpetas `01` a `13` en orden.
5. La colección guarda automáticamente los IDs de las respuestas para encadenar las solicitudes. Estos scripts solo guardan IDs; no realizan aserciones ni pruebas automatizadas.
6. La carpeta `99` contiene eliminaciones opcionales y no forma parte del flujo normal.

Los registros son ficticios para pruebas locales. Si repites el flujo sobre una base persistente, cambia valores únicos como correo, RFC, SKU, código y número de serie, o limpia la base de datos de desarrollo antes de comenzar.

Autenticación Basic Auth local: `admin` / `FireControl_Local_2026!`. Cambia estas credenciales antes de cualquier despliegue.
