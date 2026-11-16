/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculatortp0;

import java.util.Scanner;

/**
 * TP0 
 * SMIDA Emna 16/11/2026
 */
public class CalculatorTP0 {

    public static void main(String[] args) {
        int operateur; 
        int operande1 ;
        int operande2; 

        Scanner sc = new Scanner(System.in); 
        // exo 2
        System.out.println("Please enter the operator:\n" + "1) add\n" +
"2) substract\n" +
"3) multiply\n" +
"4) divide\n" +
"5) modulo" + "  \n: ");
        
        // exo 3
        operateur = sc.nextInt(); 
        System.out.println("Vous avez selectionner l'operateur numero : " + operateur);
        
        //exercice 4
        System.out.println("\n Entrer un premier entier : ");
        operande1 = sc.nextInt(); 
        System.out.println(operande1);
        
        //exercice 5 
        System.out.println("\n Entrer un deuxieme entier : ");
        operande2 = sc.nextInt(); 
        System.out.println(operande2);
        
        //exercice 6 
       
        if(operateur == 1 ) {
            System.out.println("\n Le resultat de votre "+ operateur + " est : " + (operande1 +operande2) );
       }
        else if(operateur == 2){
            System.out.println("\n Le resultat de votre "+ operateur + " est : " + (operande1 - operande2) );
                }
        else if(operateur == 3){
            System.out.println("\n Le resultat de votre "+ operateur + " est : " + (operande1 *operande2) );
                }
        else if(operateur == 4){
            System.out.println("\n Le resultat de votre "+ operateur + " est : " + (operande1 /operande2) );
                }
        else if(operateur == 5){
            System.out.println("\n Le resultat de votre "+ operateur + " est : " + (operande1 %operande2) );
                }
                
            
        }

        
        
    }
    

