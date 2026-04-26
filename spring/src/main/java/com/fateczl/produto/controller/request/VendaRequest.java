package com.fateczl.produto.controller.request;

import java.util.List;

public record VendaRequest(
        String clienteId,
        List<ItemVendaRequest> itens
) {}