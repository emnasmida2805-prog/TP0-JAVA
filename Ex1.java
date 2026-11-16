
package tp0;

import java.util.Scanner;

/**
 *
 * @author emnasmida
 */
public class Ex1 {

    public static void main(String[] args) {
        String prenom; 
        Scanner sc; 
        sc = new Scanner(System.in); 
        System.out.println("Bonjour, quel est votre prenom ? "); 
        prenom = sc.nextLine(); 
        System.out.println("Bonjour, " + prenom); 
    }
}
