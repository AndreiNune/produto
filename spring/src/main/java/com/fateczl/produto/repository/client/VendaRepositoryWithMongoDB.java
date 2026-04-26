package com.fateczl.produto.repository.client;

import com.fateczl.produto.repository.orm.VendaOrm;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VendaRepositoryWithMongoDB extends MongoRepository<VendaOrm, String> {

    Optional<VendaOrm> findByNumero(Integer numero);

    List<VendaOrm> findByClienteId(String clienteId);
}