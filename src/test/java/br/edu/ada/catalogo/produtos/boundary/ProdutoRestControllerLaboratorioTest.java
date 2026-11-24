package br.edu.ada.catalogo.produtos.boundary;

import br.edu.ada.catalogo.produtos.domain.Produto;
import br.edu.ada.catalogo.produtos.domain.ProdutoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class ProdutoRestControllerLaboratorioTest {
    @Mock
    private ProdutoService service;

    @InjectMocks
    private ProdutoRestController controller;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void givenProdutoCadastrado_whenConsultarPorId_thenResponder200ComJson() throws Exception {
        Long id = 1L;
        Produto produto = new Produto(id, "Teclado", new BigDecimal("199.90"), 5);
        when(service.buscar(id)).thenReturn(produto);

        mockMvc.perform(get("/api/produtos/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.nome").value("Teclado"))
                .andExpect(jsonPath("$.preco").value(199.90))
                .andExpect(jsonPath("$.quantidade").value(5));

        verify(service).buscar(id);
    }
}
