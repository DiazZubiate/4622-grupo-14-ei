package com.isil.pe.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PedidoRevisionDetalleDto {
    private Long pedidoId;
    private String cliente;
    private String productoCodigo;
    private BigDecimal total;
    private Boolean revisado;
    private String observacion;
    private LocalDateTime fechaRevision;

    public PedidoRevisionDetalleDto() {
    }

    public PedidoRevisionDetalleDto(Long pedidoId, String cliente, String productoCodigo,
                                    BigDecimal total, Boolean revisado, String observacion,
                                    LocalDateTime fechaRevision) {
        this.pedidoId = pedidoId;
        this.cliente = cliente;
        this.productoCodigo = productoCodigo;
        this.total = total;
        this.revisado = revisado;
        this.observacion = observacion;
        this.fechaRevision = fechaRevision;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getProductoCodigo() {
        return productoCodigo;
    }

    public void setProductoCodigo(String productoCodigo) {
        this.productoCodigo = productoCodigo;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public Boolean getRevisado() {
        return revisado;
    }

    public void setRevisado(Boolean revisado) {
        this.revisado = revisado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public LocalDateTime getFechaRevision() {
        return fechaRevision;
    }

    public void setFechaRevision(LocalDateTime fechaRevision) {
        this.fechaRevision = fechaRevision;
    }
}
