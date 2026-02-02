package edu.lua.soto.actividad3.empleados.ejercicio5;

import java.util.ArrayList;
import java.util.List;

public class ListaEmpleado {
    public static void main(String[] args) {

        List<Empleado> empleados = new ArrayList<>(); //Crear lista//
        //agregar empleados a la lista//
        empleados.add(new Empleado("Ana", 12000));
        empleados.add(new Empleado("Luis", 15000));
        empleados.add(new Empleado("Sofía", 18000));

        Empleado mejorPagado = Empresa.empleadoConMayorSalario(empleados); //se manda la lista completa al metodo//

        System.out.println(mejorPagado.getNombre());
    }
}
