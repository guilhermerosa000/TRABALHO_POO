
package Trabalho_POO;


public class Atividade2 {
    
    public static void main(String[] args) {
       
        int A[] = {97,21,34,45,5,70,74,81,92,10};
        int B[] = {11,12,13,14,15,16,17,18,19,20};
        int C[] = new int[10];
        
        System.out.println("Vetor A: ");
        
        for(int i = 0; i < A.length; i++) {
            C[i] = A[i] + B[i];
            System.out.print(A[i] + " ");
       }
        
        System.out.println("\nVetor B: ");
        
        for(int i = 0; i < B.length; i++ ) {
            
            System.out.print(B[i] + " ");
        }
        
        System.out.println("\nVetor C: ");
        
        for(int i = 0; i < C.length; i++) {
            System.out.print(C[i] + " ");
        }
    }
}
