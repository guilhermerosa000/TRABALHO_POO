/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package trabalho_poo;

/**
 *
 * @author Guilherme
 */
public class Atividade1 {
    public static void main(String[] args) {
        
        
        
        int A [] = {10,33,41,11,23,79,49,50,9,3};
        
        int B [] = new int[10];
        
        System.out.print("Vetor A: ");
        for(int i = 0; i < A.length; i++) {
            B[i] = A[i] * i;
           
            System.out.print(A[i] + " ");
            
        }
        
         System.out.print("\nVetor B: ");
        for(int i = 0; i < B.length; i++) {
            System.out.print(B[i] + " ");
        
    }
}
}