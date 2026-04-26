package com.fateczl.produto.repository.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "cliente-service", url = "http://localhost:8080")
public interface ClienteFeignClient {

    @GetMapping("/clientes/{id}")
    ClienteResponse buscarPorId(@PathVariable("id") String id);
}