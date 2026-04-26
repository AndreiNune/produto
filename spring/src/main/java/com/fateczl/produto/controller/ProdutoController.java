package com.fateczl.produto.controller;

import com.fateczl.entity.Produto;
import com.fateczl.produto.controller.adapter.ProdutoControllerAdapter;
import com.fateczl.produto.controller.request.ProdutoRequest;
import com.fateczl.produto.controller.response.ProdutoResponse;
import com.fateczl.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @GetMapping
    public List<ProdutoResponse> listarTodas() {
        return produtoRepository.findAll()
                .stream()
                .map(p -> new ProdutoResponse(
                        p.id(),
                        p.nome(),
                        p.preco()
                )).toList();
    }

    @PostMapping("v1/save")
    public ProdutoResponse criarProduto(@RequestBody ProdutoRequest request) {
        Produto save = produtoRepository.save(ProdutoControllerAdapter.cast(request));
        return new ProdutoResponse(
                save.id(),
                save.nome(),
                save.preco()
        );
    }

    @PutMapping("/{id}")
    public ProdutoResponse atualizarProduto(@PathVariable String id, @RequestBody ProdutoRequest request) {
        Produto produto = ProdutoControllerAdapter.cast(request, id);

        Produto save = produtoRepository.save(produto);

        return new ProdutoResponse(
                save.id(),
                save.nome(),
                save.preco()
        );
    }

    @DeleteMapping("/{id}")
    public String deletarProduto(@PathVariable String id) {
        produtoRepository.delete(id);

        return "Produto "+ id + " deletado com sucesso";
    }
}
