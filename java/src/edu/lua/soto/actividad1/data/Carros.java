package edu.lua.soto.actividad1.data;

public class Carros {
    private String modelo;
    private double precio;

    public Carros(String modelo, double precio) {
        this.modelo = modelo;
        this.precio = precio;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPrecio() {
        return precio;
    }
}
