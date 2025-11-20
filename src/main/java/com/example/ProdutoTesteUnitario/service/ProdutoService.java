package com.example.ProdutoTesteUnitario.service;

import com.example.ProdutoTesteUnitario.model.Produto;

import java.util.List;
import java.util.Optional;

public interface ProdutoService {
    Produto salvar(Produto produto);

    Optional<Produto> buscarPorId(Long id);

    List<Produto> listarTodos();

    void deletar(Long id);
}
