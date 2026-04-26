package com.fateczl.produto.controller.response;

import java.time.LocalDateTime;
import java.util.List;

public record VendaResponse(
        String id,
        Integer numero,
        String clienteId,
        String nomeCliente,
        List<ItemVendaResponse> itens,
        float total,
        LocalDateTime dataVenda
) {}