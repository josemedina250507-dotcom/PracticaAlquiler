/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jmmp_alquilervehiculos;

/**
 *
 * @author dam1
 */
public class Vehiculo {
    
    //ATRIBUTOS
    private String matricula;
    private String marca;
    private String modelo;
    private int cilindrada;
    private boolean disponible;
    
    
    //CONSTRUCTORES

    public Vehiculo(String matricula, String marca, String modelo, int cilindrada, boolean disponible) 
    {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.cilindrada = cilindrada;
        this.disponible = true;
           
    }
    
     public Vehiculo(Vehiculo otroVehiculo)
    {
        this.matricula = otroVehiculo.matricula;
        this.marca= otroVehiculo.marca;
        this.modelo = otroVehiculo.modelo;
        this.cilindrada = otroVehiculo.cilindrada;
        this.disponible = otroVehiculo.disponible;
    }


    public String getMatricula() {
        return matricula;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public boolean getDisponible() {
        return disponible;
    }
    public boolean isDisponible()
    {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    

    @Override
    public String toString() {
        return "\n Matricula: " + matricula + 
                "\n marca: " + marca + 
                "\n modelo: " + modelo + 
                "\n cilindrada: " + cilindrada + 
                "\n disponible: " + disponible;
    }
    
    
    
    
    
    
    
}
