<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Supervisión de Pedidos</title>
</head>
<body>
    <h2>Supervisión y Revisión de Pedidos</h2>

    <c:if test="${not empty exito}"><div style="color:green; font-weight:bold;">${exito}</div></c:if>
    <c:if test="${not empty error}"><div style="color:red; font-weight:bold;">${error}</div></c:if>
    <c:if test="${not empty errorServicio}"><div style="color:orange; font-weight:bold;">${errorServicio}</div></c:if>

    <c:if test="${not empty stats}">
        <p>
            <strong>Total:</strong> ${stats.totalPedidos} |
            <strong>Revisados:</strong> ${stats.totalRevisados} |
            <strong>Pendientes:</strong> ${stats.totalPendientes} |
            <strong>Avance:</strong> ${stats.porcentajeRevisado}%
        </p>
    </c:if>

    <p>
        Filtrar:
        <a href="${pageContext.request.contextPath}/supervision/pedidos">Todos</a> |
        <a href="${pageContext.request.contextPath}/supervision/pedidos?estado=PENDIENTE">Pendientes</a> |
        <a href="${pageContext.request.contextPath}/supervision/pedidos?estado=REVISADO">Revisados</a>
    </p>

    <table border="1" cellpadding="6" cellspacing="0">
        <thead>
            <tr>
                <th>ID</th><th>Cliente</th><th>Producto</th><th>Total</th><th>Estado</th><th>Observación / Acción</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="p" items="${pedidos}">
                <tr>
                    <td>${p.pedidoId}</td>
                    <td>${p.cliente}</td>
                    <td>${p.productoCodigo}</td>
                    <td>S/ ${p.total}</td>
                    <td>${p.revisado ? 'REVISADO' : 'PENDIENTE'}</td>
                    <td>
                        <c:choose>
                            <c:when test="${p.revisado}">
                                ${p.observacion} (${p.fechaRevision})
                            </c:when>
                            <c:otherwise>
                                <form method="post" action="${pageContext.request.contextPath}/supervision/pedidos/${p.pedidoId}/revisar">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
                                    <input type="text" name="observacion" placeholder="Observación..." required />
                                    <button type="submit">Marcar Revisado</button>
                                </form>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
