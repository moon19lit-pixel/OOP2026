package edu.lua.soto.actividad2.process;

public class Raiz {
    /**
     * Clase Raiz
     * Calcula la raíz cuadrada positiva de un número.
     */
    public int realizarOperacion(int indice, int numero) {
        int resultado = 0;
        int impar = 1;

        while (numero >= impar) {
            numero = numero - impar;
            impar = impar + 2;
            resultado++;
        }

        return resultado;
    }
}
