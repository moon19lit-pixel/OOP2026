package edu.lua.soto.actividad2.process;

public class Modulo {
    /**
     * Clase Modulo
     * Calcula el residuo de una división.
     */
    public int realizarOperacion(int a, int b) {
        while (a >= b) {
            a = a - b;
        }
        return a;
    }
}
