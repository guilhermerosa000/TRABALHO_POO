package Trabalho_POO;

import java.util.Scanner;

public class Atividade8 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double numeros[][] = new double[2][5];

        double numero;

        for (int i = 0; i < numeros.length; i++) {
            int linha = (i + 1);
            System.out.println("Linha " + linha);
            for (int j = 0; j < numeros[i].length; j++) {
                int coluna = (j + 1);

                System.out.println("Digite o valor da linha " + linha + " na posicao " + coluna);
                numero = scanner.nextDouble();

                numeros[i][j] = numero;
            }

        }
        
        System.out.println("Matriz [2]x[5]: ");
        for(int i = 0; i < numeros.length; i++) {
             int linha = (i + 1);
            System.out.println("\nLinha " + linha);
            
            for(int j = 0; j < numeros[i].length; j++) {
                 System.out.print(numeros[i][j]+ " ");
            }
        }

    }
}
