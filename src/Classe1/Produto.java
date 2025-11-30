package Classe1;

import Interface.Vendavel;

public class Produto implements Vendavel {
    private double precoUnitario = 50;
    public static final double FRETE = 15;
    private double imposto = 5;
    private double descontoParaProduto = 5;
    private double precoTotal;
    private int quantidade;

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public void calcularPrecoTotal() {

        precoTotal = precoUnitario * quantidade;
        imposto = precoTotal * imposto / 100;

        precoTotal = precoTotal + imposto + FRETE;

        System.out.println("\nO valor do seu produto com imposto e frete ficara R$ " + precoTotal);
    }

    @Override
    public void aplicarDesconto() {
        precoTotal = precoTotal - (precoTotal * descontoParaProduto / 100);

        System.out.println("\nMas com os descontos, ficara R$ " + precoTotal);
    }
}
