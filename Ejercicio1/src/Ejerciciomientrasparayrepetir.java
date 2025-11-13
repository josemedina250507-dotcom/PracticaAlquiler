/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg1;

import java.util.Scanner;

/**
 *
 * @author dam1
 */
public class Ejerciciomientrasparayrepetir {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Declaraciones de Variables
        Scanner teclado = new Scanner ( System.in);
        int numero,contador = 0 ;
        
        System.out.println("Introduzca un numero:");
        numero=teclado.nextInt() ;
        
        while( contador <= numero)
        {
            System.out.print(contador + " ");
            contador++;
        }
        
        System.out.println();
        
        teclado.close() ;
        System.out.println("------MIENTRAS------");
        contador=0;
        do
        {
            System.out.print(contador + " ");
            contador++; //Incremento
        } while (contador <= numero);
        
        System.out.println();
        
        teclado.close();
        
        System.out.println("------REPETIR------");
        
        for(int j  = 0; j <= numero; j++)
        {
            System.out.print(j + " ");
        }
        System.out.println();
        
        teclado.close() ;
            System.out.println("------PARA------");

    }
    
}
