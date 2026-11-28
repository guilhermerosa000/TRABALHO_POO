/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Trabalho_POO;


public class Atividade1 {

    
    public static void main(String[] args) {
       
        int A[] = {10,3,45,9,6,7,54,21,9,5};
        
        int B[] = new int [10];
        
        System.out.println("Vetor A: ");
        for(int i = 0; i < A.length; i++) {
            System.out.print(A[i] + " ");
            
            B[i] = A[i] * i;
        }
        
        System.out.println("\nVetor B: ");
        
        for(int i = 0; i < B.length; i++) {
            System.out.print(B[i] + " ");
        }
    }
    
}
