package com.example.ProdutoTesteUnitario.controller;

import com.example.ProdutoTesteUnitario.model.Produto;
import com.example.ProdutoTesteUnitario.service.ProdutoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProdutoService service;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void testeCriarProduto() throws Exception {
        Produto produto = new Produto(null, "Café", 10.0, 5, null);
        Produto produtoSalvo = new Produto(1L, "Café", 10.0, 5, null);

        when(service.salvar(any(Produto.class))).thenReturn(produtoSalvo);

        mockMvc.perform(
                        MockMvcRequestBuilders.post("/produto")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(produto))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Café"));

        verify(service).salvar(any(Produto.class));
    }


    @Test
    void testarListarProdutos() throws Exception {
        List<Produto> produtos = Arrays.asList(
                new Produto(1L, "Café", 10.0, 5, null),
                new Produto(2L, "Açúcar", 8.0, 3, null)
        );

        when(service.listarTodos()).thenReturn(produtos);

        mockMvc.perform(MockMvcRequestBuilders.get("/produto"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nome").value("Café"))
                .andExpect(jsonPath("$[1].nome").value("Açúcar"));

        verify(service).listarTodos();
    }


    @Test
    void testarBuscarProdutoPorIdEncontrado() throws Exception {
        Produto produto = new Produto(1L, "Café", 10.0, 5, null);

        when(service.buscarPorId(1L)).thenReturn(Optional.of(produto));

        mockMvc.perform(MockMvcRequestBuilders.get("/produto/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Café"))
                .andExpect(jsonPath("$.preco").value(10.0))
                .andExpect(jsonPath("$.quantidade").value(5));

        verify(service).buscarPorId(1L);
    }
}