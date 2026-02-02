package edu.lua.soto.actividad3.empleados.ejercicio7;

import java.util.ArrayList;
import java.util.List;

public class ListaEmpleado {
    public static void main(String[] args) {
        List<Empleado> edadPromedio= new ArrayList<>(); //creacion de la lista con sus datos de empleados, nombre y edad//
        edadPromedio.add(new Empleado("Ana", 27));
        edadPromedio.add(new Empleado("Luis", 30));
        edadPromedio.add(new Empleado("Sofia", 32));
        edadPromedio.add(new Empleado("Carla", 30));
        edadPromedio.add(new Empleado("Martin", 45));
        edadPromedio.add(new Empleado("Carolina", 25));



        double promedioedades = Promedio.edadPromedio (edadPromedio);

        System.out.println(promedioedades);
    }
}
