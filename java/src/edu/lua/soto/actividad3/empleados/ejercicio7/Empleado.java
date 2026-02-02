package edu.lua.soto.actividad3.empleados.ejercicio7;

public class Empleado {
    private String nombre;
    private double edad;

    public Empleado (String nombre, double edad){
        this.nombre=nombre;
        this.edad= edad;
    }
    public String getNombre() { return nombre;}
    public double getEdad() { return edad;}
}

