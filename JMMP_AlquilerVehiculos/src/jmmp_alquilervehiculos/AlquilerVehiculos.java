/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jmmp_alquilervehiculos;

import jmmp_alquilervehiculos.Alquiler;
import jmmp_alquilervehiculos.Cliente;
import jmmp_alquilervehiculos.Vehiculo;
import utiles.ES;
import utiles.Utilidades;

/**
 *
 * @author dam1
 */
public class AlquilerVehiculos {

    private static int MAX_VEHICULOS = 50;
    private static int MAX_CLIENTES = 50;
    private static int MAX_ALQUILERES = 50;
    private static Alquiler[] alquileres = new Alquiler[MAX_ALQUILERES];
    private static int nAlquileres;
    private static int nVehiculos;
    static int nClientes = 0;
    Cliente[] clientes = new Cliente[nClientes];
    Vehiculo[] vehiculo = new Vehiculo[nVehiculos];

    public static void main(String[] args) {

        Cliente cliente = new Cliente("8888888Z", "Antonio", "Calle Albaricoque", "Marruecos", 41016);
        System.out.println(cliente);
        System.out.println("----------------------");

        Vehiculo vehiculo = new Vehiculo("1234 FFB", "Audi", "A8", 2400, true);
        System.out.println(vehiculo);
        System.out.println("----------------------");

        Alquiler alquiler = new Alquiler(cliente, vehiculo);
        System.out.println(alquiler);
      
    byte opcion;
    do {            
       menu();
       opcion=ES.leerByte("Inserte la opcion que desea: ", (byte) 0,(byte)9);
       switch (opcion){
           case 1: 
               getCliente();
               
               break;
               
               
           
           
           
               
               
       }
     
    

    }
    }

    public static Cliente getCliente(String _dni) {

        boolean encontrar = false;
        Cliente cliente = null;
        Cliente[] _clientes = new Cliente[MAX_CLIENTES];

        for (int i = 0; i < nClientes && !encontrar; i++) {
            if (_clientes[i].getDni().equals(_dni)) {
                encontrar = true;
                cliente = _clientes[i];
            }

        }
        return cliente;
    }

    private static Vehiculo getVehiculo(String _matricula) {
        Vehiculo[] _vehiculos = new Vehiculo[MAX_VEHICULOS];
        boolean encontrar = false;
        Vehiculo vehiculo = null;

        for (int i = 0; i < nVehiculos && !encontrar; i++) {
            if (_vehiculos[i].getMatricula().equals(_matricula)) {
                encontrar = true;
                vehiculo = _vehiculos[i];
            }
        }
        return vehiculo;
    }

    private void anadirCliente(Cliente c) {
        int codigoPostal;
        String dni = ES.leerCadena("Cual es el DNI • NIE del cliente");
        while (!Utilidades.comprobarDNI(dni) || !dni.equals("1")) {
            ES.escribir("Este DNI no es valido, vuelva a introducirlo");
            ES.escribir("0 escribi 1 para saliz");
            dni = ES.leerCadena("Cual es el DNI del cliente?");
            String nombre = ES.leerCadena("Introduce el nombre del Cliente");
            String direccion = ES.leerCadena("Introduce la dirección del cliente");
            String localidad = ES.leerCadena("Introduce la localidad del cliente");
             codigoPostal = ES.leerEntero("Introduce el codigo postal del cliente");
            while (!Utilidades.comprobarCodigoPostal(codigoPostal)){
                ES.escribir("Este codigo postal no es valido, vuelva a introducirlo");
            }
            ES.escribir("0 escribir 1 para salir");
            c = new Cliente(dni, nombre, direccion, localidad, codigoPostal);
        }

        for (int i = 0; i < nClientes; i++) {
            if (clientes[i] == null) {
                clientes[i] = c;
                ES.escribir("Cliente añadido correctamente,");
                return;
            }
        }
    }

    private void borrarCliente(String _dni) {
        boolean encontrar = false;
        Cliente cliente = null;

        for (int i = 0; i < nAlquileres && !encontrar; i++) {
            if (alquileres[i].getCliente().getDni().equals(_dni)) {
                cliente = alquileres[i].getCliente();
                encontrar = true;
            }

        }
        if (encontrar) {
            ES.escribirLn("INF: El cliente tiene un alquiler. No se puede borrar");
        } else {
            quitarHueco(_dni);
            ES.escribirLn(" INF: Cliente borrado");
        }
    }

    private void quitarHueco(String _dni) {
        boolean encontrar = false;

        for (int i = 0; i < nClientes && !encontrar; i++) {
            if (clientes[i].getDni().equals(_dni)) {
                clientes[i] = null;
                clientes[i] = clientes[nClientes - 1];
                clientes[nClientes - 1] = null;
                nClientes--;
                encontrar = true;
            }
        }

    }

    private static void nuevoAlquiler(Cliente _cliente, Vehiculo _vehiculo) {
        if (_vehiculo.isDisponible()) {
            alquileres[nAlquileres] = new Alquiler(_cliente, _vehiculo);
            nAlquileres++;
            ES.escribirLn(" INF: Alquiler creado");

        } else {
            ES.escribirLn(" INF: Vehiculo no Disponible");

        }

    }

    private static void insertarAlquiler() {
        String dni, matricula;
        Cliente cliente;
        Vehiculo vehiculo;
        ES.escribirLn("Insertando alquiler");

        do {
            dni = ES.leerCadena("Introduzca el dni: ");
        } while (Utilidades.comprobarDNI(dni));

        do {
            matricula = ES.leerCadena("Introduzca la matrícula: ");
        } while (Utilidades.comprobarMatricula(matricula));

        cliente = getCliente(dni);
        if (cliente != null) {
            vehiculo = getVehiculo(matricula);
            if (vehiculo != null) {
                nuevoAlquiler(cliente, vehiculo);
            } else{
                ES.escribirLn("ERROR: Vehiculo no existe");
            }
            
        } else {
            ES.escribirLn("ERROR: Cliente no existe");
        }
    }
    
    public static void menu(){
        ES.escribirLn(" ----------MENU---------- ");
        ES.escribirLn("\t1. Añadir Cliente ");
        ES.escribirLn("\t2. Dar de baja Cliente ");
        ES.escribirLn("\t3. Listar Clientes");
        ES.escribirLn("\t4. Añadir Vehiculo");
        ES.escribirLn("\t5. Dar de  baja Vehiculo");
        ES.escribirLn("\t6. Listar Vehiculo");
        ES.escribirLn("\t7. Abrir un Alquiler");
        ES.escribirLn("\t8. Cerrar Alquiler");
        ES.escribirLn("\t9. Listar Alquileres");
        ES.escribirLn("\t0. Salir");
    }
    
    
}
        


