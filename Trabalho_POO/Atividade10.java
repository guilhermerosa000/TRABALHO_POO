package Trabalho_POO;

import java.util.Scanner;

public class Atividade10 {

    public static void main(String[] args) {

        int matriz[][] = new int[3][3];

        Scanner scanner = new Scanner(System.in);

        int numero;
        int pares = 0;
        int impares = 0;

        for (int i = 0; i < matriz.length; i++) {
            int linha = i + 1;
            System.out.println("Linha " + linha);

            for (int j = 0; j < matriz[i].length; j++) {

                int coluna = (j + 1);

                System.out.println("Digite o valor da linha " + linha + " na posicao " + coluna);

                numero = scanner.nextInt();
                matriz[i][j] = numero;
            }
        }

        System.out.println("Matriz [3]x[3]: ");
        for (int i = 0; i < matriz.length; i++) {
            int linha = (i + 1);
            System.out.println("\nLinha " + linha);

            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
                
                if(matriz[i][j] % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            }
        }
        
        System.out.println("\nNumeros pares: " + pares);
         System.out.println("Numeros impares: " + impares);
    }
}
