package edu.lua.soto.actividad2.process;

public class Potencia {
    /**
     * Clase Potencia
     * Calcula la potencia de un número usando multiplicaciones manuales.
     */
    public int realizarOperacion(int base, int exponente) {
        int resultado = 1;

        for (int i = 0; i < exponente; i++) {
            int temp = 0;
            for (int j = 0; j < resultado; j++) {
                temp = temp + base;
            }
            resultado = temp;
        }

        return resultado;
    }
}
