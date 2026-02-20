package jmmp_alquilervehiculos;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dam1
 */
public class Cliente {
    
   //ATRIBUTOS
    private String dni;
    private String nombre;
    private String direccion;
    private String localidad;
    private int CodigoPostal;
    private boolean borrarCliente;
    
    //CONSTRUCTOR

    public Cliente(String dni, String nombre, String direccion, String localidad, int CodigoPostal) {
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
        this.localidad = localidad;
        this.CodigoPostal = CodigoPostal;
    }
    
     //CONSTRUCTOR COPIA
    public Cliente(Cliente otroCliente)
    {
        this.dni = otroCliente.dni;
        this.nombre = otroCliente.nombre;
        this.direccion = otroCliente.direccion;
        this.localidad = otroCliente.localidad;
        this.CodigoPostal = otroCliente.CodigoPostal;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getLocalidad() {
        return localidad;
    }

    public int getCodigoPostal() {
        return CodigoPostal;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }
    
    

    @Override
    public String toString() {
        return "\n DNI: " + dni +  
               "\n Nombre: " + nombre + 
               "\n Direccion: " + direccion + 
               "\n Localidad: " + localidad + 
               "\n CodigoPostal: " + CodigoPostal ;
    }
    
    
    
    
    
    
    
    
}
