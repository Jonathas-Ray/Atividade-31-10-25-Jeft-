package org.example.factories;

import org.example.entities.Pessoa;

import java.util.concurrent.atomic.AtomicInteger;

public class PessoaFactory {
    private final AtomicInteger contador = new AtomicInteger(0);

    public PessoaFactory() {}

    private int getNextID(){
        return contador.incrementAndGet();
    }

    public Pessoa criarPessoa(String nome, int idade){
        Pessoa pessoa = new Pessoa(getNextID(), nome, idade);
        return pessoa;
    }
}
