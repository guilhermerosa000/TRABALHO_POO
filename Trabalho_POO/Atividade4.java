
package Trabalho_POO;

public class Atividade4 {
    
    public static void main(String[] args) {
        
        int A [] = {9,45,1,86,54,1337,8,99,1,2};
        
        int pares = 0;
        int impares = 0;
        
        for(int i = 0; i < A.length; i++) {
            
            if(A[i] % 2 == 0) {
                pares ++;
            } else {
                impares ++;
            }
        }
        
        System.out.println("Numeros Pares: " + pares);
        System.out.println("Numeros Impares: " + impares);
       
        
        double percentPar = pares /(double) A.length * 100;
        double percentImpar = impares / (double) A.length * 100;
        
        System.out.println("Percentual numeros pares: " + percentPar + "%");
        System.out.println("Percentual numeros impares: " + percentImpar + "%");
    }
}
