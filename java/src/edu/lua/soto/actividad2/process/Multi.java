package edu.lua.soto.actividad2.process;

public class Multi {
    public int realizarOperacion(int a, int b) {
        int resultado = 0;

        for (int i = 0; i < b; i++) {
            resultado = resultado + a;
        }

        return resultado;
    }
}
