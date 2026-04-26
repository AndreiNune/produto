package com.fateczl.produto.repository.client;

import java.time.LocalDate;

public record ClienteResponse(
        String id,
        String nome,
        LocalDate dataNascimento,
        EnderecoClienteResponse endereco
) {}