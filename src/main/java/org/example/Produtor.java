package org.example;

public class Produtor extends Pessoa{
    Pessoa pessoa;
    Empresa empresa;
    String cnpj;

    @Override
    public void setid(String cpf) {
        System.out.println("Digite o cnpj");
        this.cnpj = cpf;

    }

    @Override
    public String toString() {
        return "Produtor{" +
                "empresa=" + empresa.nomeFantasia +
                '}';
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public String getCnpj() {
        return cnpj;
    }
}
