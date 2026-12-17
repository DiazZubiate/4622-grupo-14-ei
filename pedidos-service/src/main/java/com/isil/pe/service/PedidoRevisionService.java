package com.isil.pe.service;

import com.isil.pe.controller.dto.PedidoRevisionDetalleDto;
import com.isil.pe.controller.dto.RevisionResponseDto;
import com.isil.pe.exception.PedidoNotFoundException;
import com.isil.pe.exception.PedidoRevisionConflictException;
import com.isil.pe.exception.RevisionBadRequestException;
import com.isil.pe.repository.PedidoRevisionJdbcRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoRevisionService {

    private final PedidoRevisionJdbcRepository repository;

    public PedidoRevisionService(PedidoRevisionJdbcRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public RevisionResponseDto revisarPedido(Long pedidoId, String observacion) {
        if (pedidoId == null || pedidoId <= 0) {
            throw new RevisionBadRequestException("El ID del pedido debe ser un número positivo.");
        }
        if (observacion == null || observacion.trim().isEmpty()) {
            throw new RevisionBadRequestException("La observación de revisión es obligatoria.");
        }
        if (!repository.existePedido(pedidoId)) {
            throw new PedidoNotFoundException("El pedido con ID " + pedidoId + " no existe.");
        }

        int actualizados = repository.marcarComoRevisado(pedidoId);
        if (actualizados == 0) {
            throw new PedidoRevisionConflictException("El pedido #" + pedidoId + " ya fue revisado anteriormente.");
        }

        LocalDateTime ahora = LocalDateTime.now();
        repository.insertarRevision(pedidoId, observacion.trim(), ahora);

        return new RevisionResponseDto(pedidoId, true, observacion.trim(), ahora);
    }

    public List<PedidoRevisionDetalleDto> listarRevisiones(String estado) {
        if (estado == null || estado.isBlank()) {
            return repository.listarPorEstado(null);
        }
        String norm = estado.trim().toUpperCase();
        if ("REVISADO".equals(norm)) {
            return repository.listarPorEstado(true);
        } else if ("PENDIENTE".equals(norm)) {
            return repository.listarPorEstado(false);
        }
        throw new RevisionBadRequestException("El estado debe ser PENDIENTE o REVISADO.");
    }
}
