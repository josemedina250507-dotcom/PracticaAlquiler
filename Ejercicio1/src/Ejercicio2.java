
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dam1
 */
public class Ejercicio2 {
     public static void main(String[] args) 
  { Scanner teclado = new Scanner (System.in);
  int contador,suma,a = 0,b;
  contador= a;
  suma=0;
          
  System.out.println("Introduzca un numero: ");
  a=teclado.nextInt();
  
  System.out.println("introduzca otro numero: ");
  b=teclado.nextInt();
  
  do
  {
     System.out.print( contador + (contador < b ? ", " : ""));

    suma += contador;
    contador++;
    
  } while (contador <= b);
        
    System.out.println("La suma total es: " + suma);

  }}

    
   

