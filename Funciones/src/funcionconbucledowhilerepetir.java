/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Funciones;

import java.util.Scanner;

/**
 *
 * @author dam1
 */
    public class funcionconbucledowhilerepetir
 {

    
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
         
    
        
        
        public static void menu()
        {   
          System.out.println("-----------------------------------------------------");
          System.out.println("                Seleccione una opción ");
          System.out.println("\t1.-Sumar (+)");
          System.out.println("\t2.-Sumar (+)");
          System.out.println("\t3.-Multiplicar (*)");
          System.out.println("\t4.-Dividir (+)");
          System.out.println("\t5.-Modulo (+)");
          System.out.println("\t0.-Salir");
          System.out.println("opción: ");
        
       }
        
        public static float realizarOperacion(int opcion, int n1, int n2)
        {
            float resultado = 0 ;
                switch (opcion)
              {
                  case 1: 
                          resultado = sumar (n1,n2);
                          
                          break ;
                  case 2: 
                          resultado = restar (n1,n2);
                         
                          break ;
                  case 3: 
                          resultado = multiplicación (n1,n2);
                          
                          break ;
                  case 4: 
                          resultado = división (n1,n2);
                          
                          break ;        
                  case 5: 
                          resultado = módulo (n1,n2);
                          
                          break ;       
                          
                }    
                return resultado;
              }
        
        
     
       
    public static void main(String[] args) 
    {
      Scanner teclado = new Scanner (System.in);
      int opcion ;
      int n1,n2 ;
      float resultado = 0 ;
      String operacion = "" ;
      
      do
      { 
         menu();
         
          opcion = teclado.nextInt();
          
          if (opcion > 0 && opcion < 6)
          {
              System.out.println("Introduzca un numero: ");
              n1 = teclado.nextInt();
              
              System.out.println("Introduzca otro numero: ");
              n2 = teclado.nextInt();
              
              realizarOperacion(opcion,n1,n2);

              }
              System.out.println("\n ----> Resultado");
      }while ( opcion !=0 ) ;
      
      


    }
}
            
          
          
          
          
       
