package com.example.ProdutoTesteUnitario.repository;

import com.example.ProdutoTesteUnitario.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria,Long> {
}
