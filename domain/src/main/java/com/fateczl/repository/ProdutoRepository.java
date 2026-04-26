package com.fateczl.repository;

import com.fateczl.entity.Produto;

import java.util.List;
import java.util.Optional;

public interface ProdutoRepository {
    Produto save(Produto produto);
    List<Produto> findAll();
    void delete(String id);
    Optional<Produto> buscarPorId(String id);
}