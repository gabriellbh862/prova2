package org.example;

public abstract class Pessoa extends Endereco{
    String nome;
    String cpf;
    int telefone;
    String dataNascimento;
    Endereco endereco2;

    public Pessoa() {
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public int getTelefone() {
        return telefone;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setEndereco2(Endereco endereco2) {
        this.endereco2 = endereco2;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract void setid(String cpf);

    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    public Endereco getEndereco2(){
        return endereco2;
    }
}
