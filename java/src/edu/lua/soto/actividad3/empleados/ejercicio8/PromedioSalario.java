package edu.lua.soto.actividad3.empleados.ejercicio8;
import java.util.List;
public class PromedioSalario {
    public static double calcularPromedio(List<Empleado> empleados) {
        double suma = 0;

        for (Empleado e : empleados) { //operacion para obtener el metodo. Primero sumando los valores y dividiendolos por la cantidad de numeros//

            suma += e.getSalario();
        }

        return suma / empleados.size();
    }

}
