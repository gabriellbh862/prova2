package org.example;

public class Empresa extends Endereco {
    int cnpj;
    String nomeFantasia;
    String razaoSocial;
    String descricao;
    Endereco endereco3;


    public Empresa() {
    }

    public int getCnpj() {
        return cnpj;
    }

    public void setCnpj(int cnpj) {
        this.cnpj = cnpj;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getDescricao() {
        return descricao;
    }


    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Endereco getEndereco3() {
        return endereco3;
    }

    public void setEndereco3(Endereco endereco3) {
        this.endereco3 = endereco3;
    }

    @Override
    public String toString() {
        return "Empresa{" +
                "descricao='" + descricao + '\'' +
                ", razaoSocial='" + razaoSocial + '\'' +
                ", nomeFantasia='" + nomeFantasia + '\'' +
                ", cnpj=" + cnpj +
                '}';
    }
}
