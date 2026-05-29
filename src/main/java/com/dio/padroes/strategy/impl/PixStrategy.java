package com.dio.padroes.strategy.impl;

import com.dio.padroes.strategy.PagamentoStrategy;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component("PIX")
public class PixStrategy implements PagamentoStrategy {
    @Override
    public String processarPagamento(Double valor) {
        String txId = UUID.randomUUID().toString().replace("-", "").toUpperCase();
        return String.format("PIX_EMITIDO | TxID: %s | Valor: R$ %.2f", txId, valor);
    }
}