package com.fateczl.produto.repository.client;

import com.fateczl.produto.repository.orm.ProdutoOrm;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProdutoRepositoryWithMongodb extends MongoRepository<ProdutoOrm, String> {
}
