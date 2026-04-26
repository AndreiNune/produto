package com.fateczl.entity;

import java.time.LocalDateTime;
import java.util.List;

public record Venda(
        String id,
        Integer numero,
        String clienteId,
        String nomeCliente,
        List<ItemVenda> itens,
        float total,
        LocalDateTime dataVenda
) {
}
