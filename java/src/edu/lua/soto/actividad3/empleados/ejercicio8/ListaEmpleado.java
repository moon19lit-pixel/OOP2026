package edu.lua.soto.actividad3.empleados.ejercicio8;
import java.util.ArrayList;
import java.util.List;

public class ListaEmpleado {
    public static void main(String[] args) {
        List<Empleado> empleado= new ArrayList<>(); //creacion de lista con sus datos de empleados//
        empleado.add(new Empleado("Ana",12000));
        empleado.add(new Empleado("Luis",15300));
        empleado.add(new Empleado("Sofia",20000));
        empleado.add(new Empleado("Carla",9000));
        empleado.add(new Empleado("Martin",18500));
        empleado.add(new Empleado("Carolina",35200));

        double promedio = PromedioSalario.calcularPromedio(empleado);
    }
}
