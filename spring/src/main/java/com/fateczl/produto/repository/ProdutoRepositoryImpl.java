package com.fateczl.produto.repository;

import com.fateczl.entity.Produto;
import com.fateczl.produto.repository.adapter.ProdutoRepositoryImplAdapter;
import com.fateczl.produto.repository.client.ProdutoRepositoryWithMongodb;
import com.fateczl.produto.repository.orm.ProdutoOrm;
import com.fateczl.repository.ProdutoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProdutoRepositoryImpl implements ProdutoRepository {

    private final ProdutoRepositoryWithMongodb repository;

    public ProdutoRepositoryImpl(ProdutoRepositoryWithMongodb repository) {
        this.repository = repository;
    }

    @Override
    public Produto save(Produto produto) {
        try {
            ProdutoOrm orm = repository.save(ProdutoRepositoryImplAdapter.cast(produto));
            return ProdutoRepositoryImplAdapter.cast(orm);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public List<Produto> findAll() {
        try {
            return repository.findAll() // vem do Mongo
                    .stream()
                    .map(orm -> ProdutoRepositoryImplAdapter.cast(orm))
                    .toList();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(String id) {
        try {
            repository.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Produto> buscarPorId(String id) {
        return repository.findById(id)
                .map(orm -> ProdutoRepositoryImplAdapter.cast(orm));
    }
}
