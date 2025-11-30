package Principal;

import Classe1.Produto;
import Classe2.Servico;

import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Produto produto = new Produto();
        Servico servico = new Servico();

        boolean rodando = true;
        System.out.println("""
                Bem vindo ao meu programa!!
                
                Aqui você escolhe qual resumo do exercicio você que ver.
                """);

        while (rodando) {
            System.out.println("""
            
                    1 - Classe 1(Produto)
                    2 - Classe 2(Serviço)
                    
                    Escolha uma opção:
                    """);
            int opcao = sc.nextInt();

            if(opcao == 1){
                System.out.println("\nO preço do seu produto é de: " + produto.getPrecoUnitario());

                System.out.println("\nQual sera a quantidade que voce ira comprar: ");
                produto.setQuantidade(sc.nextInt());

                produto.calcularPrecoTotal();
                produto.aplicarDesconto();

                System.out.println("""
                        Deseja Continuar?
                        1 - sim(Continuar no programa)
                        2 - não(Sair do programa)
                        """);
                int opcaoFinal1 = sc.nextInt();

                if (opcaoFinal1 == 1){
                    System.out.println("\nBelaza, vamos la!");
                }

                else if (opcaoFinal1 == 2){
                    System.out.println("Obrigado por acompanhar meu exercicio da Alura!");
                    rodando = false;
                }
            }

            else if(opcao == 2){
                System.out.println("\nO preço de cada serviço é de R$ " + servico.VALOR_POR_CONSULTA);

                System.out.println("\nQuantas consultas você ira querer: ");
                servico.setQuantidade(sc.nextInt());

                servico.calcularPrecoTotal();
                servico.aplicarDesconto();

                System.out.println("""
                        Deseja Continuar?
                        1 - sim(Continuar no programa)
                        2 - não(Sair do programa)
                        """);
                int opcaoFinal2 = sc.nextInt();

                if (opcaoFinal2 == 1){
                    System.out.println("\nBelaza, vamos la!");
                }

                else if (opcaoFinal2 == 2){
                    System.out.println("Obrigado por acompanhar meu exercicio da Alura!");
                    rodando = false;
                }
            }

            else{
                System.out.println("\nOpção invalida, tente novamente!");
            }

        }



    }
}
