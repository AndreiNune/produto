package com.fateczl.produto.repository.client;

public record EnderecoClienteResponse(
        String logradouro,
        String numero,
        String cidade,
        String estado
) {}