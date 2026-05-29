package com.dio.padroes.config;

import com.dio.padroes.model.Cliente;
import com.dio.padroes.model.Produto;
import com.dio.padroes.repository.ClienteRepository;
import com.dio.padroes.repository.ProdutoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public DataLoader(ClienteRepository clienteRepository, ProdutoRepository produtoRepository) {
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Cadastra Clientes Iniciais
        clienteRepository.save(new Cliente(null, "Dhiego Dev", "dhiego@email.com", "(92) 99111-2233"));
        clienteRepository.save(new Cliente(null, "Avaliador DIO", "test@dio.me", "(11) 98888-7777"));

        // Cadastra Produtos Iniciais
        Produto p1 = new Produto();
        p1.setNome("Notebook Dell G15");
        p1.setPreco(4500.00);
        p1.setEstoque(5);
        produtoRepository.save(p1);

        Produto p2 = new Produto();
        p2.setNome("Teclado Mecânico Keychron");
        p2.setPreco(650.00);
        p2.setEstoque(10);
        produtoRepository.save(p2);

        System.out.println(">> Massa de dados carregada com sucesso via H2 database.");
    }
}