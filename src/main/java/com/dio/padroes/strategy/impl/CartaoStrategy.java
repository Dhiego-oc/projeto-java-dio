package com.dio.padroes.strategy.impl;

import com.dio.padroes.strategy.PagamentoStrategy;
import org.springframework.stereotype.Component;

@Component("CARTAO")
public class CartaoStrategy implements PagamentoStrategy {
    @Override
    public String processarPagamento(Double valor) {
        double taxaMdr = 0.0299;
        double valorLiquido = valor * (1 - taxaMdr);
        return String.format("CREDITO_APROVADO | NSU: %d | Valor Bruto: R$ %.2f | Taxa Gateway: R$ %.2f",
                System.currentTimeMillis() % 1000000, valor, valor * taxaMdr);
    }
}