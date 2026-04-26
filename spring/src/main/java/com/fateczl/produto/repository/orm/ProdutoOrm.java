package com.fateczl.produto.repository.orm;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Produto")
public record ProdutoOrm(
        @Id
        String id,

        @Indexed
        String nome,
        float preco
) {
}
