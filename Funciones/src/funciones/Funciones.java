/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package funciones;

import java.util.Scanner;

/**
 *
 * @author dam1
 */
public class Funciones {
    
    public static int sumar( int n1, int n2)
    { 
        int resultado;
        
        resultado = n1 + n2 ;
        
        return resultado;   
    }
    
    public static int restar(int n1, int n2) 
    { 
        int resultado;
        
        resultado = n1 - n2 ;
        
        return resultado;   
    }
    
      public static int multiplicación(int n1, int n2) 
    { 
        int resultado;
        
        resultado = n1 * n2 ;
        
        return resultado;   
    }
      
      public static float división(float n1, float n2) 
    { 
        float resultado = 0;
        
        if ( n2 !=0 )   resultado = (float) (n1 / n2 ) ;
        
        return (resultado) ;   
    }  
   
        public static int módulo(int n1, int n2) 
    { 
        int resultado = 0;
        
       if ( n2 !=0 ) resultado = n1 % n2 ;
        
        return resultado;   
    } 
        
    public static void main(String[] args) 
    {
      Scanner teclado = new Scanner (System.in);
      int n1,n2 ;
      float resultado = 0 ;
      String operacion = "" ;
      
        System.out.print("Introduzca el primer numero: ");
        n1 = teclado.nextInt();
        
        System.out.print("Introduzca el segundo numero: ");
        n2 = teclado.nextInt();
        
        resultado = sumar (n1,n2);
        System.out.println("Resultado de la suma:" + resultado);
        
        resultado = restar (n1,n2);
        System.out.println("Resultado de la restar:" + resultado);
      
        resultado = multiplicación (n1,n2);
        System.out.println("Resultado de la multiplicación:" + resultado);
        
        resultado = división (n1,n2);
        System.out.println("Resultado de la división:" + resultado);
        
        resultado = módulo (n1,n2);
        System.out.println("Resultado de la módulo:" + resultado);
        
        
        
        
        
        
        
        
        
        
    }
    
}
