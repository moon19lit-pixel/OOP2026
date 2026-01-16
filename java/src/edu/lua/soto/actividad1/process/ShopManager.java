package edu.lua.soto.actividad1.process;

import edu.lua.soto.actividad1.data.Carros;

public class ShopManager {
    private Carros[] carros;

    public ShopManager() {
        carros = new Carros[4];
        carros[0] = new Carros("Kia Seltos", 23000);
        carros[1] = new Carros("Nissan Versa", 20000);
        carros[2] = new Carros("Chevrolet Chevy", 18000);
        carros[3] = new Carros("Toyota Corolla", 25000);
    }

    public void mostrarCarros() {
        System.out.println("=== MODELOS DISPONIBLES ===");
        for (int i = 0; i < carros.length; i++) {
            System.out.println((i + 1) + ". " + carros[i].getModelo()
                    + " - $" + carros[i].getPrecio());
        }
    }

    public Carros seleccionarCarro(int opcion) {
        if (opcion >= 1 && opcion <= 4) {
            return carros[opcion - 1];
        }
        return null;
    }
}
