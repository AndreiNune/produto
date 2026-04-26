package com.fateczl.produto.repository.adapter;

import com.fateczl.entity.Produto;
import com.fateczl.produto.repository.orm.ProdutoOrm;

public class ProdutoRepositoryImplAdapter {
    private ProdutoRepositoryImplAdapter(){}

    public static Produto cast(ProdutoOrm orm){
        return new Produto(
                orm.id(),
                orm.nome(),
                orm.preco()
        );
    }

    public static ProdutoOrm cast(Produto produto){
        return new ProdutoOrm(
                produto.id(),
                produto.nome(),
                produto.preco()
        );
    }
}
