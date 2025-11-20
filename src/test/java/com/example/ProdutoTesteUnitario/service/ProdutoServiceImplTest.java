package com.example.ProdutoTesteUnitario.service;

import com.example.ProdutoTesteUnitario.model.Produto;
import com.example.ProdutoTesteUnitario.repository.ProdutoRepository;
import com.example.ProdutoTesteUnitario.service.impl.ProdutoServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProdutoServiceImplTest {

    @Mock
    private ProdutoRepository repository;

    @InjectMocks
    private ProdutoServiceImpl service;


    @Test
    void testarSalvar() {
        Produto produto = new Produto(null, "Café", 10.0, 5, null);

        when(repository.save(produto))
                .thenReturn(new Produto(1L, "Café", 10.0, 5, null));

        Produto resultado = service.salvar(produto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Café", resultado.getNome());

        verify(repository).save(produto);
    }

    @Test
    void testarSalvar_QuandoRepositorioLancaExcecao_DeveLancarRuntimeException() {
        Produto produto = new Produto(null, "Café", 10.0, 5, null);

        when(repository.save(produto))
                .thenThrow(new RuntimeException("Erro no banco"));

        RuntimeException excecao = assertThrows(RuntimeException.class, () -> {
            service.salvar(produto);
        });

        assertEquals("Erro ao salvar produto: Erro no banco", excecao.getMessage());

        verify(repository).save(produto);
    }


    @Test
    void testarBuscarPorId() {
        Produto produto = new Produto(1L, "Café", 10.0, 5, null);

        when(repository.findById(1L))
                .thenReturn(Optional.of(produto));

        Optional<Produto> resultado = service.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Café", resultado.get().getNome());

        verify(repository).findById(anyLong());
    }


    @Test
    void testarListarTodos() {
        List<Produto> produtos = Arrays.asList(
                new Produto(1L, "Café", 10.0, 5, null),
                new Produto(2L, "Açúcar", 8.0, 3, null)
        );

        when(repository.findAll()).thenReturn(produtos);

        List<Produto> resultado = service.listarTodos();

        assertEquals(2, resultado.size());
        assertEquals("Café", resultado.get(0).getNome());
        assertEquals("Açúcar", resultado.get(1).getNome());

        verify(repository).findAll();
    }


    @Test
    void testarDeletar() {
        Long id = 1L;

        service.deletar(id);

        verify(repository).deleteById(id);
    }
}