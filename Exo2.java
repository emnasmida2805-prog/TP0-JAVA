
package tp0;

import java.util.Scanner;

/**
 * TP0 
 * SMIDA Emna 16/11/2026
 */
public class Exo2 {

    public static void main(String[] args) {
        int nb; 
        int result; 
        int ind; 
        nb=5; 
        result =0; 
        Scanner sc = new Scanner(System.in); 
        System.out.println("\n Entrer le nombre : ");
        nb = sc.nextInt(); 
        //addition des nb premiers entiers 
        ind=1; 
        while(ind <= nb){
            result = result +ind; 
            ind ++ ; 
        }
        System.out.println(); 
        System.out.println("La somme des "+ nb +" entiers est : "+ result); 

    }
}
