/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utiles;

/**
 *
 * @author dam1
 */
public class Utilidades {

  public static boolean comprobarDNI(String _dni) {
        boolean ok = false;
        String letra = _dni.substring(8, 9);

        try {
            if (calcularLetra(_dni).equals(letra)) {
                ok = true;

            }
        } catch (Exception e) {
        }
        return ok;
    }

    public static String calcularLetra(String _dni) {
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        String letra = "";
        try {
            int dni = Integer.parseInt(_dni.substring(0, 8));
            int resto = dni % 23; // Algoritmo módulo 23 [2, 10]
            letra = letras.substring(resto, resto + 1);
        } catch (Exception e) {
            ES.escribir("Este DNI no existe");
        }

        return letra;
    }

    public static boolean comprobarCodigoPostal(int _codigoPostal) {
        boolean ok = false;
        try {
            if (_codigoPostal > 01000 && _codigoPostal < 52007) {
                ok = true;
            } else {
                ES.escribirLn("Codigo postal no valido, por favor escribalo bien");
            }
        } catch (Exception e) {
        }
        return ok;
    }
    
    public static boolean comprobarMatricula(String _matricula){
        if (_matricula.toUpperCase().matches("^[0-9]{4}[BCDFGJKLMNPQRSTVWXYZ]{3}$")) {
           return true; 
            
        }else{
           return false;
        }

    }
   
}
