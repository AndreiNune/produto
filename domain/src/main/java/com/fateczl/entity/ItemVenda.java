package com.fateczl.entity;

public record ItemVenda(
        String produtoId,
        String nomeProduto,
        Integer quantidade,
        float precoUnitario
) {}