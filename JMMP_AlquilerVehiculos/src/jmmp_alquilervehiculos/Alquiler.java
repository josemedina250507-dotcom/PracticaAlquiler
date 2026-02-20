/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jmmp_alquilervehiculos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author dam1
 */
public class Alquiler 
{
    //ATRIBUTOS
    private final DateTimeFormatter FORMATO_FECHA =  DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private LocalDateTime  fecha;
    private double PRECIO_DIA = 22.99 ;
    private int dias ;
    private Cliente cliente ;
    private Vehiculo turismo ;
    
    public Alquiler (Cliente cliente,Vehiculo turismo)
    {
      this.turismo = turismo ;
      this.cliente = cliente ;
      this.fecha = LocalDateTime.now();
      this.dias = 0 ;
      this.turismo.setDisponible(false);  
    }

    public DateTimeFormatter getFORMATO_FECHA() {
        return FORMATO_FECHA;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public double getPRECIO_DIA() {
        return PRECIO_DIA;
    }

    public int getDias() {
        return dias;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Vehiculo getTurismo() {
        return turismo;
    }
    
    //METODOS
    
    private int diferenciaDias(LocalDateTime fecha1, LocalDateTime fechadeCierre)
    {
        int diasEntre = (int) ChronoUnit.DAYS.between(fechadeCierre, fecha1);
        System.out.println( "Días entre fecha1 y fecha2: " + diasEntre);
        
        return diasEntre ;
    }
    
    public void Cerrar ()
    {
        LocalDateTime fechadeCierre= LocalDateTime.now() ;
        dias = diferenciaDias(fecha, fechadeCierre);
        if (dias==0) 
        {
            dias++;
        }
        
        System.out.println("La fecha en la que se realizo el alquiler es: ") ;
        diferenciaDias(fecha, fechadeCierre) ;
        turismo.setDisponible(true) ;
    }
    
    private double precioAlquiler()
    {
     double precioFinal;
     precioFinal = PRECIO_DIA * dias ;
      
     return precioFinal;
    }

    @Override
    public String toString() {
        return "\n Cliente: " + cliente +  
               "\n Turismo: " + turismo + 
               "\n Dias: " + dias + 
               "\n Precio Dia: " + PRECIO_DIA + 
               "\n Fecha: " + fecha.format(FORMATO_FECHA) ;
    }
    
    
    
            
            
            
            
            
            
            
            
            
            
            
            
}
