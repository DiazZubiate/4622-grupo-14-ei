package com.isil.pe.repository;

import com.isil.pe.controller.dto.PedidoRevisionDetalleDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class PedidoRevisionJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public PedidoRevisionJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean existePedido(Long pedidoId) {
        Integer count = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM pedido WHERE id = ?", Integer.class, pedidoId);
        return count != null && count > 0;
    }

    public int marcarComoRevisado(Long pedidoId) {
        return jdbcTemplate.update(
            "UPDATE pedido SET revisado = TRUE WHERE id = ? AND revisado = FALSE", pedidoId);
    }

    public void insertarRevision(Long pedidoId, String observacion, LocalDateTime fechaRevision) {
        jdbcTemplate.update(
            "INSERT INTO pedido_revision (pedido_id, observacion, fecha_revision) VALUES (?, ?, ?)",
            pedidoId, observacion, Timestamp.valueOf(fechaRevision));
    }

    public List<PedidoRevisionDetalleDto> listarPorEstado(Boolean soloRevisados) {
        String baseSql = """
            SELECT p.id AS pedido_id, p.cliente, p.producto_codigo, p.total,
                   p.revisado, pr.observacion, pr.fecha_revision
            FROM pedido p
            LEFT JOIN pedido_revision pr ON p.id = pr.pedido_id
            """;

        if (soloRevisados == null) {
            return jdbcTemplate.query(baseSql + " ORDER BY p.id DESC", this::mapearDetalle);
        }
        return jdbcTemplate.query(
            baseSql + " WHERE p.revisado = ? ORDER BY p.id DESC",
            this::mapearDetalle, soloRevisados);
    }

    private PedidoRevisionDetalleDto mapearDetalle(ResultSet rs, int rowNum) throws SQLException {
        Timestamp ts = rs.getTimestamp("fecha_revision");
        return new PedidoRevisionDetalleDto(
            rs.getLong("pedido_id"),
            rs.getString("cliente"),
            rs.getString("producto_codigo"),
            rs.getBigDecimal("total"),
            rs.getBoolean("revisado"),
            rs.getString("observacion"),
            ts != null ? ts.toLocalDateTime() : null
        );
    }
}
