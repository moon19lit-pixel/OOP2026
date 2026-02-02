package edu.lua.soto.actividad3.ejercicios;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.ArrayList;
import java.util.List;

import edu.lua.soto.actividad3.empleados.ejercicio8.Empleado;
import edu.lua.soto.actividad3.empleados.ejercicio8.PromedioSalario;
import org.junit.jupiter.api.Test;

public class PromedioSalarioTest {
    @Test
    void calcularPromedio_debeCalcularCorrectamente() {

        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Ana", 12000));
        empleados.add(new Empleado("Luis", 15300));
        empleados.add(new Empleado("Sofia", 20000));
        empleados.add(new Empleado("Carla", 9000));
        empleados.add(new Empleado("Martin", 18500));
        empleados.add(new Empleado("Carolina", 35200));

        double resultado = PromedioSalario.calcularPromedio(empleados);
        double esperado = 18333.33;
        assertEquals(esperado, resultado, 0.01);
    }

}
