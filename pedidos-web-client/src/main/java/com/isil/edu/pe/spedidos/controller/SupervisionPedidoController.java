package com.isil.edu.pe.spedidos.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/supervision/pedidos")
public class SupervisionPedidoController {

    private final RestClient gatewayClient;

    public SupervisionPedidoController(
            @Value("") String gatewayUrl) {
        this.gatewayClient = RestClient.builder().baseUrl(gatewayUrl).build();
    }

    @GetMapping
    public String verSupervision(
            @RequestParam(name = "estado", required = false) String estado,
            Model model) {
        try {
            String uriLista = (estado == null || estado.isBlank())
                ? "/api/v1/reportes/revisiones"
                : "/api/v1/reportes/revisiones?estado=" + estado;

            List<Map<String, Object>> pedidos = gatewayClient.get()
                .uri(uriLista)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {});

            Map<String, Object> stats = gatewayClient.get()
                .uri("/api/v1/reportes/estadisticas/revisiones")
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});

            model.addAttribute("pedidos", pedidos != null ? pedidos : List.of());
            model.addAttribute("stats", stats);
            model.addAttribute("estadoSeleccionado", estado);
        } catch (Exception ex) {
            model.addAttribute("pedidos", List.of());
            model.addAttribute("errorServicio", "No se pudo conectar con el servicio de reportes a través del Gateway.");
        }
        return "supervision-pedidos";
    }

    @PostMapping("/{id}/revisar")
    public String revisarPedido(
            @PathVariable("id") Long id,
            @RequestParam("observacion") String observacion,
            RedirectAttributes redirectAttributes) {
        try {
            gatewayClient.post()
                .uri("/api/v1/pedidos/{id}/revisiones", id)
                .body(Map.of("observacion", observacion))
                .retrieve()
                .toBodilessEntity();
            redirectAttributes.addFlashAttribute("exito", "Pedido #" + id + " marcado como REVISADO correctamente.");
        } catch (RestClientResponseException ex) {
            if (ex.getStatusCode().value() == 409) {
                redirectAttributes.addFlashAttribute("error", "El pedido #" + id + " ya fue revisado anteriormente.");
            } else if (ex.getStatusCode().value() == 404) {
                redirectAttributes.addFlashAttribute("error", "El pedido #" + id + " no existe.");
            } else {
                redirectAttributes.addFlashAttribute("error", "Datos inválidos: ingrese una observación válida.");
            }
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("error", "No se pudo registrar la revisión en este momento.");
        }
        return "redirect:/supervision/pedidos";
    }
}