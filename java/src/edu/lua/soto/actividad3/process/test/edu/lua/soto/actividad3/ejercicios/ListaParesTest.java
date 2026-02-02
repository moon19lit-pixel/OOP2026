package edu.lua.soto.actividad3.ejercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class ListaParesTest {
    @Test
    void testContarPares() {

            List<Integer> numeros = Arrays.asList(3, 4, 5, 7, 6);
            int resultadoEsperado = 2;

            int resultadoReal = ListaPares.contarPares(numeros);
            assertEquals(resultadoEsperado, resultadoReal, "Debería haber encontrado exactamente 2 números pares");
        }

        @Test
        public void testListaSinPares() {
            // Probamos un caso donde no hay pares
            List<Integer> numeros = Arrays.asList(1, 3, 5);
            int resultadoReal = ListaPares.contarPares(numeros);

            assertEquals(0, resultadoReal, "Si no hay pares, el resultado debe ser 0");
        }
    }

