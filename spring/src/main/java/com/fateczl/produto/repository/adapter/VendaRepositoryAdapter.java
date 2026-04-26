package com.fateczl.produto.repository.adapter;

import com.fateczl.entity.ItemVenda;
import com.fateczl.entity.Venda;
import com.fateczl.produto.repository.orm.ItemVendaOrm;
import com.fateczl.produto.repository.orm.VendaOrm;

import java.util.List;
import java.util.stream.Collectors;

public class VendaRepositoryAdapter {

    private VendaRepositoryAdapter() {}

    public static Venda castOrm(VendaOrm orm) {
        List<ItemVenda> itens = orm.itens().stream()
                .map(i -> new ItemVenda(
                        i.produtoId(),
                        i.nomeProduto(),
                        i.quantidade(),
                        i.precoUnitario()
                ))
                .collect(Collectors.toList());

        return new Venda(
                orm.id(),
                orm.numero(),
                orm.clienteId(),
                orm.nomeCliente(),
                itens,
                orm.total(),
                orm.dataVenda()
        );
    }

    public static VendaOrm castEntity(Venda entity) {
        List<ItemVendaOrm> itens = entity.itens().stream()
                .map(i -> new ItemVendaOrm(
                        i.produtoId(),
                        i.nomeProduto(),
                        i.quantidade(),
                        i.precoUnitario()
                ))
                .collect(Collectors.toList());

        return new VendaOrm(
                entity.id(),
                entity.numero(),
                entity.clienteId(),
                entity.nomeCliente(),
                itens,
                entity.total(),
                entity.dataVenda()
        );
    }
}