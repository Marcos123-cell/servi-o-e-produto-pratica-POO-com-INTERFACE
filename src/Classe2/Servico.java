package Classe2;

import Interface.Vendavel;

public class Servico implements Vendavel {
    public static final double VALOR_POR_CONSULTA = 35;
    private double precoTotal;
    private double precoTotalSemDesconto;
    private double desconto = 10;
    private int quantidade;



    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoTotal() {
        return precoTotal;
    }

    public void setPrecoTotal(double precoTotal) {
        this.precoTotal = precoTotal;
    }

    @Override
    public void calcularPrecoTotal() {
        precoTotal = VALOR_POR_CONSULTA * quantidade;
        precoTotalSemDesconto = VALOR_POR_CONSULTA * quantidade;

        if(quantidade >= 3){
            System.out.println("\nO total das suas consultas sem desconto ficaria R$ " + precoTotal);
        }else{
            System.out.println("\nSuas consultas ficarão R$ " + precoTotalSemDesconto);
        }
    }

    @Override
    public void aplicarDesconto() {
        precoTotal = precoTotal - (precoTotal * desconto / 100);
        if(quantidade >= 3){
            System.out.println("\nO total da sua consulta com desconto ficara R$ " + precoTotal);
        }else{
            System.out.println("Infelizmente voc^não teve desconto.");
        }
    }
}
