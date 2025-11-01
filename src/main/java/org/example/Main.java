package org.example;

import org.example.entities.Pessoa;
import org.example.factories.PessoaFactory;

public class Main {
    PessoaFactory pessoaFactory = new PessoaFactory();
    Pessoa pessoa1 = pessoaFactory.criarPessoa("Ray", 28);
}