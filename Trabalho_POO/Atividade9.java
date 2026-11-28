
package Trabalho_POO;

import java.util.Random;


public class Atividade9 {
    
    public static void main(String[] args) {
        
        int matriz[][] = new int[4][4];
        
        Random random = new Random();
        int maior = 0;
        int linhaMaior = 0;
        int colunaMaior = 0;
        
        for(int i = 0; i < matriz.length; i++) {
           for(int j = 0; j < matriz[i].length; j++) {
                
               matriz[i][j] = random.nextInt(10);
            } 
    }
        System.out.println("Matriz [4]x[4] ");
        
        for(int i = 0; i < matriz.length; i++) {
            int linha = i;
            System.out.println("\nLinha " + linha);
            
            
            for(int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j]+ " ");
                
                if(matriz[i][j] > maior) {
                    maior = matriz[i][j];
                    linhaMaior = i;
                    colunaMaior = j;
                }
            }
        }
        
        System.out.println("\nMaior numero: " + maior + " encontrado na linha[" + linhaMaior + "] X coluna [" + colunaMaior + "]");
}
}
