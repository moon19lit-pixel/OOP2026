package edu.lua.soto.actividad3.ejercicios;
import static org.junit.jupiter.api.Assertions.assertEquals;

import edu.lua.soto.actividad3.empleados.ejercicio5.Empleado;
import edu.lua.soto.actividad3.empleados.ejercicio5.Empresa;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class EmpresaTest {
    @Test
    public void testEmpleadoConMayorSalario() {

        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Ana", 12000));
        empleados.add(new Empleado("Luis", 15000));
        empleados.add(new Empleado("Sofía", 18000));

        Empleado resultado = Empresa.empleadoConMayorSalario(empleados);

        assertEquals("Sofía", resultado.getNombre());
        assertEquals(18000, resultado.getSalario());
    }

}
