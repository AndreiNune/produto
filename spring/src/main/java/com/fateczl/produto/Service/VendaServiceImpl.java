package com.fateczl.produto.Service;

import com.fateczl.entity.ItemVenda;
import com.fateczl.entity.Produto;
import com.fateczl.entity.Venda;
import com.fateczl.produto.repository.client.ClienteFeignClient;
import com.fateczl.produto.repository.client.ClienteResponse;
import com.fateczl.repository.ProdutoRepository;
import com.fateczl.repository.VendaRepository;
import com.fateczl.service.VendaService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class VendaServiceImpl implements VendaService {

    private final VendaRepository vendaRepository;
    private final ProdutoRepository produtoRepository;
    private final ClienteFeignClient clienteFeignClient;

    public VendaServiceImpl(VendaRepository vendaRepository,
                            ProdutoRepository produtoRepository,
                            ClienteFeignClient clienteFeignClient) {
        this.vendaRepository = vendaRepository;
        this.produtoRepository = produtoRepository;
        this.clienteFeignClient = clienteFeignClient;
    }

    @Override
    public Venda realizarVenda(Venda venda) {

        // Busca o cliente no serviço de cliente com o feign
        ClienteResponse cliente = clienteFeignClient.buscarPorId(venda.clienteId());
        if (cliente == null) {
            throw new RuntimeException("Cliente não encontrado: " + venda.clienteId());
        }

        // Enriquece itens com dados atuais do produto e calcula preços
        List<ItemVenda> itensEnriquecidos = venda.itens().stream().map(item -> {
            Produto produto = produtoRepository.buscarPorId(item.produtoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado: " + item.produtoId()));
            return new ItemVenda(
                    produto.id(),
                    produto.nome(),
                    item.quantidade(),
                    produto.preco()
            );
        }).toList();

        // Calcula total da venda
        float total = itensEnriquecidos.stream()
                .map(i -> i.precoUnitario() * i.quantidade())
                .reduce(0f, Float::sum);

        // Gera número sequencial da venda
        int proximoNumero = vendaRepository.listar().size() + 1;

        Venda vendaCompleta = new Venda(
                null,
                proximoNumero,
                cliente.id(),
                cliente.nome(),
                itensEnriquecidos,
                total,
                LocalDateTime.now()
        );

        return vendaRepository.salvar(vendaCompleta);
    }

    @Override
    public List<Venda> listarVendas() {
        return vendaRepository.listar();
    }

    @Override
    public Venda consultarVendaPorNumero(Integer numero) {
        return vendaRepository.buscarPorNumero(numero)
                .orElseThrow(() -> new RuntimeException("Venda não encontrada: " + numero));
    }

    @Override
    public List<Venda> listarComprasPorCliente(String clienteId) {
        return vendaRepository.buscarPorClienteId(clienteId);
    }
}