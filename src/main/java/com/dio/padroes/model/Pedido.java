package com.dio.padroes.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Cliente cliente;

    @ManyToOne
    private Produto produto;

    private Integer quantidade;
    private Double valorTotal;
    private String formaPagamento;

    @Enumerated(EnumType.STRING)
    private StatusPedido status;

    private LocalDateTime dataCriacao;
    private String detalhesTransacao;

    public Pedido() {}

    private Pedido(PedidoBuilder builder) {
        this.cliente = builder.cliente;
        this.produto = builder.produto;
        this.quantidade = builder.quantidade;
        this.formaPagamento = builder.formaPagamento;
        this.valorTotal = builder.valorTotal;
        this.status = builder.status;
        this.dataCriacao = builder.dataCriacao;
        this.detalhesTransacao = builder.detalhesTransacao;
    }

    public Long getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Produto getProduto() { return produto; }
    public Integer getQuantidade() { return quantidade; }
    public Double getValorTotal() { return valorTotal; }
    public String getFormaPagamento() { return formaPagamento; }
    public StatusPedido getStatus() { return status; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public String getDetailsTransacao() { return detalhesTransacao; }

    public static class PedidoBuilder {
        private Cliente cliente;
        private Produto produto;
        private Integer quantidade;
        private String formaPagamento;
        private Double valorTotal;
        private StatusPedido status = StatusPedido.PROCESSANDO;
        private LocalDateTime dataCriacao = LocalDateTime.now();
        private String detalhesTransacao;

        public PedidoBuilder cliente(Cliente cliente) {
            this.cliente = cliente;
            return this;
        }

        public PedidoBuilder produto(Produto produto) {
            this.produto = produto;
            return this;
        }

        public PedidoBuilder quantidade(Integer quantidade) {
            this.quantidade = quantidade;
            return this;
        }

        public PedidoBuilder formaPagamento(String formaPagamento) {
            this.formaPagamento = formaPagamento;
            return this;
        }

        public PedidoBuilder valorTotal(Double valorTotal) {
            this.valorTotal = valorTotal;
            return this;
        }

        public PedidoBuilder detalhesTransacao(String detalhesTransacao) {
            this.detalhesTransacao = detalhesTransacao;
            return this;
        }

        public PedidoBuilder status(StatusPedido status) {
            this.status = status;
            return this;
        }

        public Pedido build() {
            if (cliente == null || produto == null || quantidade == null || quantidade <= 0) {
                throw new IllegalArgumentException("Parâmetros insuficientes para a construção do Pedido.");
            }
            return new Pedido(this);
        }
    }
}