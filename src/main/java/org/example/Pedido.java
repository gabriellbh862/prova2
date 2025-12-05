package org.example;

import java.util.Formattable;

public class Pedido extends Empresa{
    Produto p;
    int qtd;
    FormaPagamento f;
    boolean status;
    Empresa emp;

    public Empresa getEmp() {
        return emp;
    }

    public void setEmp(Empresa emp) {
        this.emp = emp;
    }

    public void setF(FormaPagamento f) {
        this.f = f;
    }

    public void setQtd(int qtd) {
        this.qtd = qtd;
    }

    public void setP(Produto p) {
        this.p = p;
    }

    public Produto getP() {
        return p;
    }

    public int getQtd() {
        return qtd;
    }

    public FormaPagamento getF() {
        return f;
    }

    public void FinalizarPedido(){
        if(this.qtd>p.quantidade){
            System.out.println("nao há produtos suficientes");
        }else{
            p.quantidade=p.quantidade-qtd;
            System.out.println("pedido com sucesso");
        }
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "produto=" + p +
                ", qtd=" + qtd +
                ", forma de pagamento=" + f +
                '}';
    }
}
