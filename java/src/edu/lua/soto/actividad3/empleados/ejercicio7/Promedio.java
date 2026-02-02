package edu.lua.soto.actividad3.empleados.ejercicio7;


import java.util.List;

public class Promedio {
    public static double edadPromedio (List<Empleado> empleados){
        double sumaEdades = 0;


        for (Empleado e : empleados) { //operacion para obtener el promedio de la edad de los empleados de la lista//
            sumaEdades += e.getEdad();
        }

        double promedio = sumaEdades / empleados.size();
        return promedio;
    }

}
