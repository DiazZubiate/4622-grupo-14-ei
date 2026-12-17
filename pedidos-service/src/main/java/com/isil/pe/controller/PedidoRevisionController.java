package com.isil.pe.controller;

import com.isil.pe.controller.dto.PedidoRevisionDetalleDto;
import com.isil.pe.controller.dto.RevisionRequestDto;
import com.isil.pe.controller.dto.RevisionResponseDto;
import com.isil.pe.service.PedidoRevisionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidoRevisionController {

    private final PedidoRevisionService revisionService;

    public PedidoRevisionController(PedidoRevisionService revisionService) {
        this.revisionService = revisionService;
    }

    @PostMapping("/{id}/revisiones")
    public ResponseEntity<RevisionResponseDto> registrarRevision(
            @PathVariable("id") Long id,
            @RequestBody(required = false) RevisionRequestDto request) {
        String observacion = (request != null) ? request.getObservacion() : null;
        RevisionResponseDto respuesta = revisionService.revisarPedido(id, observacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping("/revisiones")
    public ResponseEntity<List<PedidoRevisionDetalleDto>> listarRevisiones(
            @RequestParam(name = "estado", required = false) String estado) {
        return ResponseEntity.ok(revisionService.listarRevisiones(estado));
    }
}
