package com.dio.padroes.strategy.impl;

import com.dio.padroes.strategy.PagamentoStrategy;
import org.springframework.stereotype.Component;

@Component("BOLETO")
public class BoletoStrategy implements PagamentoStrategy {
    @Override
    public String processarPagamento(Double valor) {
        long codigoBarrasSufixo = Math.round(valor * 100);
        return String.format("BOLETO_GERADO | Linha Digitável: 34191.79001 01043.513184 91020.150008 7 90000%05d", codigoBarrasSufixo);
    }
}