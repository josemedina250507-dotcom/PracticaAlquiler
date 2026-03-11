/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jmmp_alquilervehiculos;

import jmmp_alquilervehiculos.Enumerados.TipoCombustible;

/**
 *
 * @author dam1
 */
public class Turismo extends Vehiculo {

    protected int nPuertas;
    protected TipoCombustible tipoCombustible;

    public Turismo(int nPuertas, TipoCombustible tipoCombustible, String matricula, String marca, String modelo, int cilindrada) {
        super(matricula, marca, modelo, cilindrada);
        this.nPuertas = nPuertas;
        this.tipoCombustible = tipoCombustible;
    }

    public int getnPuertas() {
        return nPuertas;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\tTurismo: ");
        sb.append("-----------------------");
        sb.append(super.toString());
        sb.append("\n Numero de puertas: ").append(nPuertas);
        sb.append("\n Tipo de combustible: ").append(tipoCombustible);
        sb.append("");
        return sb.toString();
    }

}
