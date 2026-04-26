package com.fateczl.produto.controller.request;

public record ItemVendaRequest(
        String produtoId,
        Integer quantidade
) {}