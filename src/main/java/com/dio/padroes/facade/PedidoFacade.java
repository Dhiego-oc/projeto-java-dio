package com.dio.padroes.facade;

import com.dio.padroes.model.*;
import com.dio.padroes.repository.PedidoRepository;
import com.dio.padroes.service.*;
import com.dio.padroes.strategy.PagamentoStrategy;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class PedidoFacade {

    private final ClienteService clienteService;
    private final ProdutoService produtoService;
    private final PedidoRepository pedidoRepository;
    private final Map<String, PagamentoStrategy> estrategiasPagamento;

    public PedidoFacade(ClienteService clienteService, ProdutoService produtoService,
                        PedidoRepository pedidoRepository, Map<String, PagamentoStrategy> estrategiasPagamento) {
        this.clienteService = clienteService;
        this.produtoService = produtoService;
        this.pedidoRepository = pedidoRepository;
        this.estrategiasPagamento = estrategiasPagamento;
    }

    public Pedido criarEProcessarPedido(Long clienteId, Long produtoId, Integer quantidade, String formaPagamento) {
        Cliente cliente = clienteService.buscarPorId(clienteId);
        Produto produto = produtoService.buscarPorId(produtoId);

        if (produto.getEstoque() < quantidade) {
            throw new RuntimeException("Saldo de estoque insuficiente para o produto: " + produto.getNome());
        }

        produto.setEstoque(produto.getEstoque() - quantidade);
        produtoService.salvar(produto);

        double valorTotal = produto.getPreco() * quantidade;

        PagamentoStrategy estrategia = estrategiasPagamento.get(formaPagamento.toUpperCase());
        if (estrategia == null) {
            throw new IllegalArgumentException("Forma de pagamento não suportada: " + formaPagamento);
        }
        String comprovanteTransacao = estrategia.processarPagamento(valorTotal);

        Pedido novoPedido = new Pedido.PedidoBuilder()
                .cliente(cliente)
                .produto(produto)
                .quantidade(quantidade)
                .valorTotal(valorTotal)
                .formaPagamento(formaPagamento.toUpperCase())
                .detalhesTransacao(comprovanteTransacao)
                .status(StatusPedido.CONCLUIDO)
                .build();

        return pedidoRepository.save(novoPedido);
    }
}