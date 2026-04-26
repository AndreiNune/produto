package com.fateczl.produto.controller.adapter;

import com.fateczl.entity.ItemVenda;
import com.fateczl.entity.Venda;
import com.fateczl.produto.controller.request.ProdutoRequest;
import com.fateczl.entity.Produto;
import com.fateczl.produto.controller.request.VendaRequest;
import com.fateczl.produto.controller.response.ItemVendaResponse;
import com.fateczl.produto.controller.response.VendaResponse;

import java.util.List;
import java.util.UUID;

public class ProdutoControllerAdapter {
    private ProdutoControllerAdapter(){
    }

    public static Produto cast(ProdutoRequest request){
        return new Produto(
                UUID.randomUUID().toString(),
                request.nome(),
                request.preco()
        );
    }

    public static Produto cast(ProdutoRequest request, String id){
        return new Produto(
                id,
                request.nome(),
                request.preco()
        );
    }

    public static Venda castVenda(VendaRequest request) {
        List<ItemVenda> itens = request.itens().stream()
                .map(i -> new ItemVenda(i.produtoId(), null, i.quantidade(), 0))
                .toList();
        return new Venda(null, null, request.clienteId(), null, itens, 0, null);
    }

    public static VendaResponse toVendaResponse(Venda venda) {
        List<ItemVendaResponse> itens = venda.itens().stream()
                .map(i -> new ItemVendaResponse(
                        i.produtoId(),
                        i.nomeProduto(),
                        i.quantidade(),
                        i.precoUnitario()))
                .toList();
        return new VendaResponse(
                venda.id(),
                venda.numero(),
                venda.clienteId(),
                venda.nomeCliente(),
                itens,
                venda.total(),
                venda.dataVenda()
        );
    }

}
