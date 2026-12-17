package com.isil.pe.controller.dto;

public class RevisionRequestDto {
    private String observacion;

    public RevisionRequestDto() {
    }

    public RevisionRequestDto(String observacion) {
        this.observacion = observacion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}
