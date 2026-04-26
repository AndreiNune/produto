package com.fateczl.produto.repository;

import com.fateczl.entity.Venda;
import com.fateczl.produto.repository.adapter.VendaRepositoryAdapter;
import com.fateczl.produto.repository.client.VendaRepositoryWithMongoDB;
import com.fateczl.produto.repository.orm.VendaOrm;
import com.fateczl.repository.VendaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class VendaRepositoryImpl implements VendaRepository {

    private final VendaRepositoryWithMongoDB repository;

    public VendaRepositoryImpl(VendaRepositoryWithMongoDB repository) {
        this.repository = repository;
    }

    @Override
    public Venda salvar(Venda venda) {
        VendaOrm orm = VendaRepositoryAdapter.castEntity(venda);
        VendaOrm ormSaved = repository.save(orm);
        return VendaRepositoryAdapter.castOrm(ormSaved);
    }

    @Override
    public List<Venda> listar() {
        return repository.findAll()
                .stream()
                .map(VendaRepositoryAdapter::castOrm)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Venda> buscarPorNumero(Integer numero) {
        return repository.findByNumero(numero)
                .map(VendaRepositoryAdapter::castOrm);
    }

    @Override
    public List<Venda> buscarPorClienteId(String clienteId) {
        return repository.findByClienteId(clienteId)
                .stream()
                .map(VendaRepositoryAdapter::castOrm)
                .collect(Collectors.toList());
    }
}