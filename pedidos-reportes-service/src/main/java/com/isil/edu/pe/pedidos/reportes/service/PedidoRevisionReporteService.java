package com.isil.edu.pe.pedidos.reportes.service;

import com.isil.edu.pe.pedidos.reportes.client.PedidosRevisionClient;
import com.isil.edu.pe.pedidos.reportes.controller.dto.EstadisticasRevisionDto;
import com.isil.edu.pe.pedidos.reportes.controller.dto.PedidoRevisionReporteDto;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class PedidoRevisionReporteService {

    private final PedidosRevisionClient client;

    public PedidoRevisionReporteService(PedidosRevisionClient client) {
        this.client = client;
    }

    public List<PedidoRevisionReporteDto> listar(String estado) {
        if (estado != null && !estado.isBlank()) {
            String norm = estado.trim().toUpperCase();
            if (!"PENDIENTE".equals(norm) && !"REVISADO".equals(norm)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Estado inválido. Use PENDIENTE o REVISADO.");
            }
            return client.obtenerRevisiones(norm);
        }
        return client.obtenerRevisiones(null);
    }

    public EstadisticasRevisionDto calcularEstadisticas() {
        List<PedidoRevisionReporteDto> todos = client.obtenerRevisiones(null);
        long total = todos.size();
        long revisados = todos.stream().filter(p -> Boolean.TRUE.equals(p.getRevisado())).count();
        long pendientes = total - revisados;
        double porcentaje = total == 0 ? 0.0 :
            BigDecimal.valueOf((revisados * 100.0) / total)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();

        return new EstadisticasRevisionDto(total, revisados, pendientes, porcentaje);
    }
}
