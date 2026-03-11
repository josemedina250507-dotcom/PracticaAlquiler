/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utiles;

import java.util.Scanner;

/**
 *
 * @author dam1
 */
public class ES
{
    static public byte leerByte( String _msg, byte _min, byte _max)
    {
        Scanner s = new Scanner(System.in);
        boolean datoValido = false;
        
        Byte num = 0;
        do 
        {
            try 
            {
                System.out.print( _msg);
                num = Byte.parseByte( s.nextLine());
                
                if( num >= _min && num <= _max)
                    datoValido = true;
                else 
                    System.out.printf("Debe ser un n�mero entre %d y %d.\n", _min, _max);
            } 
            catch (Exception e) 
            {
                System.out.print( "El dato introducido no es correcto");
                System.out.println( " Por favor, introduzca un valor correcto.");
            }
        } while (!datoValido);
        
        return num ;
    }
    
    
    static public int leerEntero( String _msg)
    {
        Scanner s = new Scanner(System.in);
        boolean datoValido = false;
        
        int num = 0;
        do 
        {
            try 
            {
                System.out.print( _msg);
                num = Integer.parseInt( s.nextLine());
                
                
                datoValido = true;
                
            } 
            catch (Exception e) 
            {
                System.out.print( "El dato introducido no es correcto");
                System.out.println( " Por favor, introduzca un valor correcto.");
            }
        } while (!datoValido);
        
        return num ;
    }
    
    static public boolean leerboolean(String msg)
    {
       boolean respuesta = false;
       Scanner s = new Scanner(System.in);
       boolean datoValido = false;
       String Cadena;
       do
       {
         try 
            {
                System.out.print( msg);
                Cadena=  s.nextLine();
                
                datoValido = true;   
                if(Cadena.toUpperCase().equals ("SI") || Cadena.toUpperCase().equals("S"))
                {
                    datoValido = true;
                    respuesta = true;
                }
                else if(Cadena.toUpperCase().equals ("NO") || Cadena.toUpperCase().equals("N"))
                {
                    datoValido=true;
                    respuesta= false ;
                }
              
            } 
            catch (Exception e)
            {
                System.out.println("El dato introducido no es correcto");
                System.out.println("Porfavor, introduzca: SI o NO,S o N, si o no, s o n. ");
            }  
       } while (!datoValido);
       
       return respuesta;
    }
    
    static public byte leerByte( String _msg)
    {
        Scanner s = new Scanner(System.in);
        boolean datoValido = false;
        
        byte num = 0;
        do 
        {
            try 
            {
                System.out.print( _msg);
                num = Byte.parseByte( s.nextLine());
                
                datoValido = true;                
            } 
            catch (Exception e) 
            {
                System.out.print( "El dato introducido no es correcto");
                System.out.println( " Por favor, introduzca un valor correcto.");
            }
        } while (!datoValido);
        
        return num ;
    }
    
    static public String leerCadena( String _msg)
    {
        Scanner s = new Scanner(System.in);
        String cadena = "" ;
        System.out.print( _msg);
        
        cadena = s.nextLine();               
                
        
        return cadena ;
    }
    
    public static void escribirLn( String _cadena)
    {
        System.out.println( _cadena );
    }
    
    public static void escribir( String _cadena)
    {
        System.out.print( _cadena );
    }

    public static boolean escribirArchivo(String alquileres_AJBMtxt, String datos, boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}


