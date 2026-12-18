package com.isil.edu.pe.pedidos.reportes.client;

import com.isil.edu.pe.pedidos.reportes.controller.dto.PedidoRevisionReporteDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class PedidosRevisionClient {

    private final RestClient restClient;

    public PedidosRevisionClient(
            @Qualifier("loadBalancedRestClientBuilder") RestClient.Builder builder) {
        this.restClient = builder.baseUrl("http://pedidos-service").build();
    }

    public List<PedidoRevisionReporteDto> obtenerRevisiones(String estado) {
        try {
            String uri = (estado == null || estado.isBlank())
                ? "/api/v1/pedidos/revisiones"
                : "/api/v1/pedidos/revisiones?estado=" + estado.trim().toUpperCase();

            List<PedidoRevisionReporteDto> resultado = restClient.get()
                .uri(uri)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
            return resultado != null ? resultado : List.of();
        } catch (RestClientException ex) {
            throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "El servicio pedidos-service no está disponible en este momento.");
        }
    }
}