package com.dio.padroes.controller;

import com.dio.padroes.facade.PedidoFacade;
import com.dio.padroes.model.Pedido;
import com.dio.padroes.repository.PedidoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoFacade pedidoFacade;
    private final PedidoRepository pedidoRepository;

    public PedidoController(PedidoFacade pedidoFacade, PedidoRepository pedidoRepository) {
        this.pedidoFacade = pedidoFacade;
        this.pedidoRepository = pedidoRepository;
    }

    @PostMapping
    public ResponseEntity<Pedido> realizarPedido(@Valid @RequestBody PedidoRequest request) {
        Pedido pedidoProcessado = pedidoFacade.criarEProcessarPedido(
                request.getClienteId(),
                request.getProdutoId(),
                request.getQuantidade(),
                request.getFormaPagamento()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoProcessado);
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> listarTodos() {
        return ResponseEntity.ok(pedidoRepository.findAll());
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Pedido>> buscarPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(pedidoRepository.findByClienteId(clienteId));
    }
}