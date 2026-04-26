package com.fateczl.produto.controller.request;

public record ProdutoRequest (
        String id,
        String nome,
        float preco
){
}
