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
    private static int nAlquileres = 0;
    private static int nVehiculos = 0;
    private static int nClientes = 0;

    public static Cliente[] clientes = new Cliente[MAX_CLIENTES];
    public static Vehiculo[] vehiculos = new Vehiculo[MAX_VEHICULOS];
    

    public static void main(String[] args) {

        byte op;
        do {            
            
       
        menu();

        op = ES.leerByte("Escribe la opción que quiera");
        switch (op) {
            case 1:
                Cliente c = insertarCliente();
                anadirCliente(c);
                break;
            case 2:
                boolean ok = false;
                String dni = null;
                do {
                    try {
                        dni = ES.leerCadena("Escribe el DNI");
                        if (utiles.Utilidades.comprobarDNI(dni)) {
                            ES.escribirLn("DNI valido");
                            ok = true;

                        } else {
                            ES.escribirLn("DNI invalido, vuelva a intentarlo");
                            dni = ES.leerCadena("Vuelva a escribir el DNI");
                        }

                    } catch (Exception e) {
                        ES.escribirLn("Eso no es un dni, repita el proceso");
                    }
                } while (!ok);
                bajaCliente(dni);
                break;
            case 3:
                listarClientes();
                break;
            case 4:
                for (int i = 0; i < nClientes; i++) {
                    if (clientes[i] != null && clientes[i].isBaja()) {
                        System.out.println(clientes[i]);
                    }
                }
                break;
            case 5:
                Vehiculo v = insertaVehiculo();
                anadirVehiculo(v);
                break;
            case 6:
                String matricula = null;
                matricula = ES.leerCadena("Introduce la matricula del Vehiculo");
                bajaVehiculos(matricula);
                break;
            case 7:
                listarVehiculos();
                break;
            case 8:
                for (int i = 0; i < nVehiculos; i++) {
                    if (AlquilerVehiculos.vehiculos != null && vehiculos[i].isBaja()) {
                        System.out.println(vehiculos[i]);
                    }
                }
                break;
            case 9:
                insertarAlquiler();
                break;
            case 10:
                matricula = null;
                matricula = ES.leerCadena("Escriba la matricula");
                cerrarAlquiler(matricula);
                break;
            case 11:
                listarVehiculos();
                break;
        } 
      } while (op!=0);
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

    private static Cliente insertarCliente() {
        Cliente c;

        int codigoPostal;
        String dni = null;
        boolean ok = false;
        do {
                    try {
                        dni = ES.leerCadena("Escriba el dni\n");
                        if (utiles.Utilidades.comprobarDNI(dni)) {
                            ES.escribirLn("DNI valido");
                            ok = true;
                        } else {
                            ES.escribirLn("DNI invalido, vuelva a intentarlo");
                        }
                    } catch (Exception e) {
                        ES.escribirLn("Eso no es un dni, repita el proceso");
                    }
                } while (!ok);
        codigoPostal = ES.leerEntero("Introduce el codigo postal del cliente");
        while (!Utilidades.comprobarCodigoPostal(codigoPostal)) {
            ES.escribir("Este codigo postal no es valido, vuelva a introducirlo");
        }
        String nombre = ES.leerCadena("Introduce el nombre del Cliente");
        String direccion = ES.leerCadena("Introduce la dirección del cliente");
        String localidad = ES.leerCadena("Introduce la localidad del cliente");

        return c = new Cliente(dni, nombre, direccion, localidad, codigoPostal);
    }

    private static void anadirCliente(Cliente c) {
        clientes[nClientes] = c;
        nClientes++;
        ES.escribirLn("El Cliente se ha anadido correctamente");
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
            } else {
                ES.escribirLn("ERROR: Vehiculo no existe");
            }

        } else {
            ES.escribirLn("ERROR: Cliente no existe");
        }

    }

    public static boolean guardarAlquiler() {
        String datos = " ";
        for (int i = 0; i < nAlquileres; i++) {
            if (alquileres[i] != null) {
                datos += "ALQUILER#";
                datos += alquileres[i].getCliente().getDni() + "#";
                datos += alquileres[i].getTurismo().getMatricula() + "\n";
            }
        }
        return ES.escribirArchivo("alquileres_AJBM.txt", datos, true);
    }

    public static boolean guardarVehiculos() {
        String datos = " ";

        for (int i = 0; i < nVehiculos; i++) {
            if (vehiculos[i] != null) {

                Vehiculo v = vehiculos[i];

                if (v instanceof Deportivo) {
                    Deportivo d = (Deportivo) v;

                    datos = "VEHICULO#DEPORTIVO#";
                    datos = d.getMatricula() + "#";
                    datos = d.getMarca() + "#";
                    datos = d.getModelo() + "#";
                    datos = d.getCilindrada() + "#";
                    datos = d.getnPuertas() + "#";
                    datos = d.getTipoCombustible() + "#";
                    datos = d.isDescapotable() + "#";
                    datos = d.getCambio() + "#";
                    datos = d.isBaja() + "\n";
                } else if (v instanceof Familiar) {
                    Familiar f = (Familiar) v;

                    datos += "VEHICULO#FAMILIAR#";
                    datos += f.getMatricula() + "#";
                    datos += f.getMarca() + "#";
                    datos += f.getModelo() + "#";
                    datos += f.getCilindrada() + "#";
                    datos += f.getnPuertas() + "#";
                    datos += f.getTipoCombustible() + "#";
                    datos += f.getnPlazas() + "#";
                    datos += f.isSillaBebe() + "#";
                    datos += f.isBaja() + "\n";
                } else if (v instanceof Furgoneta) {
                    Furgoneta f = (Furgoneta) v;

                    datos += "VEHICULO#FURGONETA#";
                    datos += f.getMatricula() + "#";
                    datos += f.getMarca() + "#";
                    datos += f.getModelo() + "#";
                    datos += f.getCilindrada() + "#";
                    datos += f.getPma() + "#";
                    datos += f.getVolumen() + "#";
                    datos += f.isRefrigerado() + "#";
                    datos += f.getTamanio() + "#";
                    datos += f.isBaja() + "\n";
                }
            }
        }
        return false;
    }

    public static void bajaCliente(String _dni) {
        boolean enc = false;
        for (int i = 0; i < nAlquileres && !enc; i++) {
            if (alquileres[i].getCliente().getDni().equalsIgnoreCase(_dni)) {
                ES.escribirLn("No se puede dar de baja a un cliente con un alquiler activo");
                enc = true;
                break;

            }

        }  
        if (enc) {
            for (int i = 0; i < nClientes && !enc; i++) {
                if (clientes[i].getDni().equalsIgnoreCase(_dni)) {
                    clientes[i].setBaja(true);
                    ES.escribirLn("Cliente dado de baja correctamente");
                    enc = true;
                    break;
                }
            }
        }

        if (!enc) {
            ES.escribirLn("El cliente no existe");

        }
    }

    public static void listarClientes() {
        for (int i = 0; i < nClientes; i++) {
            if (clientes[i] != null && !clientes[i].isBaja()) {
                ES.escribirLn(clientes[i].toString());
            } else {
                ES.escribirLn("No hay + clientes");
            }
        }
    }

    private static void anadirVehiculo(Vehiculo v) {
        vehiculos[nVehiculos] = v;
        nVehiculos++;
        ES.escribirLn("Vehiculo anadido correctamente");

    }

    private static Vehiculo insertaVehiculo() {
        Vehiculo v;
        String matricula;
        boolean fin = false;

        do {
            matricula = ES.leerCadena("escribe la matricula\n");
            try {
                if (Utilidades.comprobarMatricula(matricula)) {
                    ES.escribirLn("Matricula valida");
                } else {
                    ES.escribirLn("Matricula invalida, por favor vuelva a intentarlo");
                }
            } catch (Exception e) {
                ES.escribirLn("Vaya... eso no parece un DNI");
            }
        } while (!Utilidades.comprobarMatricula(matricula));

        String marca = ES.leerCadena("Introduce la marca del vehiculo \n");
        String modelo = ES.leerCadena("Introduce el modelo del vehiculo \n");
        int cilindrada = ES.leerEntero("Introduce la cilindrada del vehiculo \n");
        return v = new Vehiculo(matricula, marca, modelo, cilindrada);
    }

    public static void listarVehiculos() {

        for (int i = 0; i < nVehiculos; i++) {
            if (vehiculos[i] != null) {
                ES.escribirLn(vehiculos[i].toString());
            } else {
                ES.escribirLn("No quean mas vehiculos");
            }
        }
    }

    public static void listarAlquileres() {
        for (int i = 0; i < nAlquileres; i++) {
            if (alquileres[i] != null) {
                ES.escribirLn(alquileres[i].toString());

            } else {
                ES.escribirLn("No quedan mas alquileres");
            }

        }
    }

    public static void cerrarAlquiler(String _matricula) {
        boolean enc = false;
        for (int i = 0; i < nAlquileres && !enc; i++) {
            if (alquileres[i].getTurismo().getMatricula().equalsIgnoreCase(_matricula) && !alquileres[i].getTurismo().isDisponible()) {
                alquileres[i].Cerrar();
                ES.escribirLn("Se ha cerrado el alquiler correctamente");
                ES.escribirLn(alquileres[i].toString());
                enc = true;
            }
        }
        if (!enc) {
            ES.escribirLn("No alquiler para esta matricula");

        }
    }

    public static void bajaVehiculos(String _matricula) {
        boolean enc = false;
        for (int i = 0; i < nAlquileres && !enc; i++) {
            if (alquileres[i].getTurismo().getMatricula().equalsIgnoreCase(_matricula)) {
                ES.escribirLn("No se puede dar de baja el vehiculo con un alquiler activo");
                enc = true;
                break;
            }
        }
        if (!enc) {
            for (int i = 0; i < nVehiculos && !enc; i++) {
                if (vehiculos[i].getMatricula().equalsIgnoreCase(_matricula)) {
                    vehiculos[i].setDisponible(false);
                    ES.escribirLn("Vehiculo dado de baja correctamente");
                    enc = true;
                    break;
                }
            }
        }
        if (!enc) {
            ES.escribirLn("No se ha encontrado ningún vehiculo con esa matricula");
        }

    }

    public static void menu() {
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
        ES.escribirLn("\t10. Listar Alquileres");
        ES.escribirLn("\t11. Listar Vehiculos");
        ES.escribirLn("\t0. Salir");
    }

}
