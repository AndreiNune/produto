package com.fateczl.produto.repository.orm;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "vendas")
public record VendaOrm(
        @Id
        String id,
        Integer numero,
        String clienteId,
        String nomeCliente,
        List<ItemVendaOrm> itens,
        float total,
        LocalDateTime dataVenda
) {}