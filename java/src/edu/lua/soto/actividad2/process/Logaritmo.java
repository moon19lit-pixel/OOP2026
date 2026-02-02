package edu.lua.soto.actividad2.process;
/**
 * Clase Logaritmo
 * Calcula el logaritmo entero usando divisiones sucesivas.
 */
public class Logaritmo {
    public int realizarOperacion(int base, int numero) {
        int contador = 0;

        while (numero >= base) {
            int temp = numero;
            int resultado = 0;

            while (temp >= base) {
                temp = temp - base;
                resultado++;
            }

            numero = resultado;
            contador++;
        }

        return contador;
    }
}
