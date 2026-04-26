package com.fateczl.produto.repository.orm;

import java.math.BigDecimal;

public record ItemVendaOrm(
        String produtoId,
        String nomeProduto,
        Integer quantidade,
        float precoUnitario
) {}