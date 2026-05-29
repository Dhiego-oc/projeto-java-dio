package com.dio.padroes.strategy;

public interface PagamentoStrategy {
    String processarPagamento(Double valor);
}