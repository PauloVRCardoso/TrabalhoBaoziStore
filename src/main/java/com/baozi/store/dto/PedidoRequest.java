package com.baozi.store.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Corpo JSON recebido em POST/PUT /pedidos:
 * { "clienteId": 1, "produtoId": 1, "quantidade": 5 }
 */
public record PedidoRequest(
        @NotNull(message = "clienteId e obrigatorio") Long clienteId,
        @NotNull(message = "produtoId e obrigatorio") Long produtoId,
        @NotNull(message = "quantidade e obrigatoria")
        @Min(value = 1, message = "A quantidade deve ser no minimo 1") Integer quantidade) {
}
