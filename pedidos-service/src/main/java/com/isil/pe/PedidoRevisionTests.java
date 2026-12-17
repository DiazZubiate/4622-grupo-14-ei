package com.isil.pe;

import com.isil.pe.controller.PedidoRevisionController;
import com.isil.pe.exception.PedidoRevisionConflictException;
import com.isil.pe.repository.PedidoRevisionJdbcRepository;
import com.isil.pe.service.PedidoRevisionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PedidoRevisionController.class)
class PedidoRevisionTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PedidoRevisionService revisionService;

    // Prueba 1: Revisión válida con commit lógico
    @Test
    void revisarPedido_valido_ejecutaUpdateEInsert() {
        PedidoRevisionJdbcRepository repo = mock(PedidoRevisionJdbcRepository.class);
        when(repo.existePedido(1L)).thenReturn(true);
        when(repo.marcarComoRevisado(1L)).thenReturn(1);

        PedidoRevisionService service = new PedidoRevisionService(repo);
        var resp = service.revisarPedido(1L, "Conforme");

        assertTrue(resp.getRevisado());
        assertEquals(1L, resp.getPedidoId());
        verify(repo).marcarComoRevisado(1L);
        verify(repo).insertarRevision(eq(1L), eq("Conforme"), any(LocalDateTime.class));
    }

    // Prueba 2: Fallo en INSERT propaga excepción para rollback @Transactional
    @Test
    void revisarPedido_fallaInsert_lanzaExcepcionParaRollback() {
        PedidoRevisionJdbcRepository repo = mock(PedidoRevisionJdbcRepository.class);
        when(repo.existePedido(2L)).thenReturn(true);
        when(repo.marcarComoRevisado(2L)).thenReturn(1);
        doThrow(new RuntimeException("Error simulado en INSERT"))
            .when(repo).insertarRevision(eq(2L), anyString(), any(LocalDateTime.class));

        PedidoRevisionService service = new PedidoRevisionService(repo);
        assertThrows(RuntimeException.class, () -> service.revisarPedido(2L, "Fallo"));
    }

    // Prueba 3: Contrato HTTP MockMvc -> 409 Conflict por duplicado
    @Test
    void postRevision_duplicado_retorna409Conflict() throws Exception {
        when(revisionService.revisarPedido(eq(1L), anyString()))
            .thenThrow(new PedidoRevisionConflictException("Ya revisado"));

        mockMvc.perform(post("/api/v1/pedidos/1/revisiones")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"observacion\":\"Intento duplicado\"}"))
            .andExpect(status().isConflict());
    }
}
