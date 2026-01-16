package edu.lua.soto.actividad1;

import edu.lua.soto.actividad1.data.Carros;
import edu.lua.soto.actividad1.data.Ticket;
import edu.lua.soto.actividad1.process.ShopManager;
import edu.lua.soto.actividad1.ui.CLI;

public class Main {
    public static void main(String[] args) {

        ShopManager shop = new ShopManager();
        CLI cli = new CLI();
        Ticket ticket = new Ticket();

        shop.mostrarCarros();

        int opcion = cli.pedirOpcion();
        Carros carroSeleccionado = shop.seleccionarCarro(opcion);

        if (carroSeleccionado == null) {
            System.out.println("Opción no válida.");
            return;
        }

        String nombre = cli.pedirNombre();
        ticket.mostrarTicket(nombre, carroSeleccionado);
    }
}

