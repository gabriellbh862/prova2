package org.example;

public class Clientes extends Pessoa {
    String nome;
    String cpf;
    int telefone;
    String dataNascimento;
    int quadra;

    public Clientes() {
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public void setid(String cpf) {
        System.out.println("digite o cpf:");
        this.cpf = cpf;
    }


    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
}
