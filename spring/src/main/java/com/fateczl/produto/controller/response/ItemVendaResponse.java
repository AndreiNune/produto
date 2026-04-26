package com.fateczl.produto.controller.response;

public record ItemVendaResponse(
        String produtoId,
        String nomeProduto,
        Integer quantidade,
        float precoUnitario
) {}