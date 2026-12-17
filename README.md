# Evaluación Integral - NRC 4622 (Grupo 14)

## Requisitos
- Java 21 y Maven
- MySQL (base de datos `pedidosdb`) y SQL Server (inventario)
- Servidor WildFly para `inventario-service`

## Orden de arranque
1. Bases de datos (MySQL y SQL Server) y script `database/02_migracion_revision_pedidos.sql`
2. `discovery-server` (8761) e `inventario-service` (8082 / WildFly)
3. `pedidos-service` (8085) y `pedidos-reportes-service` (8083)
4. `api-gateway` (18080)
5. `pedidos-web-client` (8081)

## Rutas principales vía Gateway (`http://localhost:18080`)
- `POST /api/v1/pedidos/{id}/revisiones` — Registra revisión única de un pedido (`201`, `400`, `404`, `409`)
- `GET /api/v1/reportes/revisiones?estado=PENDIENTE|REVISADO` — Lista revisiones vía `pedidos-reportes-service`
- `GET /api/v1/reportes/estadisticas/revisiones` — Obtiene totales y porcentaje de avance

## Pruebas
- JUnit / Maven: ejecutar `mvn test` en los proyectos Spring modificados
- Postman: importar `postman/ei-grupo-14-collection.json` y ejecutar en Runner con `baseGateway=http://localhost:18080`

## Alcance y limitaciones
- Una transacción local `@Transactional` en MySQL no revierte una llamada HTTP previa ya confirmada en el servicio de inventario de Jakarta EE.
- No se reintenta automáticamente un `POST` de reserva ni de revisión ante timeout para evitar duplicidades.
