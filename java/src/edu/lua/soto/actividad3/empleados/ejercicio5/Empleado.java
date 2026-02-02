package edu.lua.soto.actividad3.empleados.ejercicio5;


public class Empleado {
    private String nombre;
    private double salario;
//constructor//
    public Empleado(String nombre, double salario) {
        this.nombre = nombre; //parametro del constructor//
        this.salario = salario;//parametro del constructor//
        //this. es el atributo de la clase//
    }

    public String getNombre() {
        return nombre;
    } //devuelve el nombre del empleado//

    public double getSalario() {
        return salario;
    } //devuelve el salario del empleado//

}
