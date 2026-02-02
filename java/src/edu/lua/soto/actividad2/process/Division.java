package edu.lua.soto.actividad2.process;
/**
 * Clase Division
 * Realiza la división entera usando restas repetidas.
 */
public class Division {
    public int realizarOperacion(int a, int b) {
        int contador = 0;

        while (a >= b) {
            a = a - b;
            contador++;
        }

        return contador;
    }
}
