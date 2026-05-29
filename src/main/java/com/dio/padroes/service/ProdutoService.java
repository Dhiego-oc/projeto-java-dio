package com.dio.padroes.service;

import com.dio.padroes.model.Produto;
import com.dio.padroes.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> buscarTodos() { return repository.findAll(); }
    public Produto buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }
    public Produto salvar(Produto produto) { return repository.save(produto); }
}