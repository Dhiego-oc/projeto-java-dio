package com.dio.padroes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal de inicialização da API de Gerenciamento de Pedidos.
 * Configura o contexto do Spring Boot e inicializa o container IoC.
 */
@SpringBootApplication
public class PadroesProjetoApplication {

    public static void main(String[] args) {
        SpringApplication.run(PadroesProjetoApplication.class, args);
    }
}