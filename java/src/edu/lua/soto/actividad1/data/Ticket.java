package edu.lua.soto.actividad1.data;
import java.time.LocalDate;
public class Ticket {
    public void mostrarTicket(String nombre, Carros carro) {
        LocalDate fecha = LocalDate.now();

        System.out.println("\n=== TICKET DE COMPRA ===");
        System.out.println("Cliente: " + nombre);
        System.out.println("Fecha: " + fecha);
        System.out.println("Modelo: " + carro.getModelo());
        System.out.println("Total a pagar: $" + carro.getPrecio());
    }

}
