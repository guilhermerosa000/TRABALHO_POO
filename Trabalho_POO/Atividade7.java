package Trabalho_POO;

import java.util.Scanner;

public class Atividade7 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int numeros[] = new int[10];

        int num;

        for (int i = 0; i < numeros.length; i++) {

            System.out.println("Digite o numero " + (i + 1) + ":");

            num = scanner.nextInt();

            numeros[i] = num;
        }

        System.out.println("Vetor Original: ");

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1 - i; j++) {
                   
                if(numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }

        System.out.println("\nVetor Ordenado: ");

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
    }
}
