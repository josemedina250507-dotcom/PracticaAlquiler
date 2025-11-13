/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1;

import java.util.Scanner;

/**
 *
 * @author dam1
 */
public class Ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner teclado = new Scanner( System.in );
        int numero,doble ;
        
        System.out.println("Introduzca un numero: "); //Escribir "Introduzca un numero:"
        numero=teclado.nextInt() ; // leer numero
        
        
         System.out.println("Motrando numero introducido: " + numero) ;
         
         
         doble = numero * 2 ;
         
         System.out.println("El doble del numero es: " + doble) ;
         System.out.println("El triple del numero es: " + (numero *3)) ;
       
          
         
    }
    
}