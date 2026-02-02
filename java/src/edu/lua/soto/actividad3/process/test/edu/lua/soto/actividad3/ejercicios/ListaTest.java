package edu.lua.soto.actividad3.ejercicios;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ListaTest {
        @Test
        public void testMoverCeros() {

            Lista procesador = new Lista();
            List<Integer> entrada = Arrays.asList(0, 1, 0, 3, 12);
            List<Integer> esperado = Arrays.asList(1, 3, 12, 0, 0);


            List<Integer> resultado = procesador.MoverCerosderecha(entrada);

            assertEquals(esperado, resultado, "La lista debería tener los ceros al final");


        }
    }
