package com.isil.edu.pe.pedidos.reportes.controller;

import com.isil.edu.pe.pedidos.reportes.controller.dto.EstadisticasRevisionDto;
import com.isil.edu.pe.pedidos.reportes.controller.dto.PedidoRevisionReporteDto;
import com.isil.edu.pe.pedidos.reportes.service.PedidoRevisionReporteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidoRevisionReporteController {

    private final PedidoRevisionReporteService service;

    public PedidoRevisionReporteController(PedidoRevisionReporteService service) {
        this.service = service;
    }

    @GetMapping("/revisiones")
    public ResponseEntity<List<PedidoRevisionReporteDto>> listar(
            @RequestParam(name = "estado", required = false) String estado) {
        return ResponseEntity.ok(service.listar(estado));
    }

    @GetMapping("/estadisticas/revisiones")
    public ResponseEntity<EstadisticasRevisionDto> estadisticas() {
        return ResponseEntity.ok(service.calcularEstadisticas());
    }
}
