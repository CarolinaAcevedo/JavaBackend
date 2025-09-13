# pedido-producto-backend

Proyecto Spring Boot minimal para gestionar productos, clientes y pedidos.

Endpoints principales:
- POST /api/productos
- GET  /api/productos
- POST /api/clientes
- POST /api/pedidos

Configura variables de entorno para la conexión a la base de datos:
- DB_URL, DB_USER, DB_PASS

Construir:
mvn clean package

Ejecutar:
java -jar target/pedido-producto-backend-0.0.1-SNAPSHOT.jar
