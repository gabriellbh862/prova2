package org.example;
import java.util.ArrayList;
import java.util.List;
public class Produto {
    String nome;
    String descricao;
    int quantidade;
    double preco;
    ArrayList<Produto> produtos;
    Produtor produtor;
    String categoria;
    String subcategoria;



    public Produto() {
        produtos = new ArrayList<Produto>();
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getSubcategoria() {
        return subcategoria;
    }

    public void setSubcategoria(String subcategoria) {
        this.subcategoria = subcategoria;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setProdutor(Produtor produtor) {
        this.produtor = produtor;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPreco() {
        return preco;
    }


    public void mostraarProdutos() {
       for(Produto produto : produtos) {
           System.out.println("O nome é:"+produto.nome);
           System.out.println("a descricao:"+produto.descricao);
           System.out.println("A categoria:"+produto.categoria);
           System.out.println("A subcategoria:"+produto.subcategoria);
       }
    }

    public Produtor getProdutor() {
        return produtor;
    }
}
