package edu.lua.soto.actividad3.empleados.ejercicio5;

import java.util.List;

public class Empresa { //representa la lógica//
    public static Empleado empleadoConMayorSalario(List<Empleado> empleados) {
        Empleado mayor = empleados.get(0); //asume que el primer empleado tiene el salario mayos, esto como punto de partida y comparar//

        for (Empleado e : empleados) { //recorre uno por uno a todos los empleados de la lista//
            if (e.getSalario() > mayor.getSalario()) { //compara el salario del empleado actual e con el que se cree que es mayor para comparar//
                mayor = e;
            }
        }

        return mayor;
    }
}

