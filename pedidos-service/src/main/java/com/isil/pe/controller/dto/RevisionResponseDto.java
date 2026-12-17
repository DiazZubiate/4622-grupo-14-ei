package com.isil.pe.controller.dto;

import java.time.LocalDateTime;

public class RevisionResponseDto {
    private Long pedidoId;
    private Boolean revisado;
    private String observacion;
    private LocalDateTime fechaRevision;

    public RevisionResponseDto() {
    }

    public RevisionResponseDto(Long pedidoId, Boolean revisado, String observacion, LocalDateTime fechaRevision) {
        this.pedidoId = pedidoId;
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
