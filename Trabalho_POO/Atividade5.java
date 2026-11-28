package Trabalho_POO;

import java.util.Scanner;

public class Atividade5 {

    public static void main(String[] args) {

        double Nota1[] = new double[10];
        double Nota2[] = new double[10];
        double Result[] = new double[10];

        Scanner scanner = new Scanner(System.in);

        double n1;
        double n2;
        
        for(int i = 0; i < Nota1.length; i++) {
            
            System.out.println("Aluno " + (i + 1));
            
            System.out.println("Digite a nota 1: ");
            n1 = scanner.nextDouble();
            Nota1[i] = n1;
            
            System.out.println("Digite a nota 2: ");
            n2 = scanner.nextDouble();
            Nota2[i] = n2;
            
            Result[i] = (Nota1[i] + Nota2[i]) / 2;
            
        }
        
        
        for(int i = 0; i < Nota2.length; i++) {
            
            System.out.println("Aluno " + (i + 1));
            
            
            System.out.println("Média: " + Result[i]);
            
            if(Result[i] >= 7){
                System.out.println("Aprovado");
            } else {
                System.out.println("Reprovado");
            }
        }

    }

}
