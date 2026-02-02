package edu.lua.soto.actividad3.ejercicios;
import static org.junit.jupiter.api.Assertions.assertEquals;
import edu.lua.soto.actividad3.empleados.ejercicio7.Empleado;
import edu.lua.soto.actividad3.empleados.ejercicio7.Promedio;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;


public class PromedioTest {

    @Test
    void testEdadPromedio() {
        // Arrange (preparar datos)
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Ana", 27));
        empleados.add(new Empleado("Luis", 30));
        empleados.add(new Empleado("Sofia", 32));
        empleados.add(new Empleado("Carla", 30));
        empleados.add(new Empleado("Martin", 45));
        empleados.add(new Empleado("Carolina", 25));

        double resultado = Promedio.edadPromedio(empleados);

        double esperado = (27 + 30 + 32 + 30 + 45 + 25) / 6.0;
        assertEquals(esperado, resultado, 0.001);
    }
}
