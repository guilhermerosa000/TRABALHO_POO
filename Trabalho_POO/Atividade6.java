package Trabalho_POO;

import java.util.Scanner;

public class Atividade6 {

    public static void main(String[] args) {

        int A[] = new int[6];
        int B[] = new int[6];

        Scanner scanner = new Scanner(System.in);

        int num;

        for (int i = 0; i < A.length; i++) {

            System.out.println("Digite o numero " + (i + 1) + ":");

            num = scanner.nextInt();

            A[i] = num;
            
            
        }
        
        System.out.println("Vetor A: ");
        
        for(int i = 0; i < A.length; i++) {
            System.out.print( A[i] +" ");
            
            if(A[i] % 2 == 0) {
                B[i] = 1;
            } else {
                B[i] = 0;
            }
        }
        
        System.out.println("\nVetor B: ");
        
        for(int i = 0; i < B.length; i++) {
            System.out.print( B[i] + " ");
        }

    }
}
