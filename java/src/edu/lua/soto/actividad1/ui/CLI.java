package edu.lua.soto.actividad1.ui;
import java.util.Scanner;
public class CLI {
    private Scanner scanner = new Scanner(System.in);

    public int pedirOpcion() {
        System.out.print("Seleccione un modelo (1-4): ");
        int opcion = scanner.nextInt();
        scanner.nextLine(); // LIMPIA el buffer
        return opcion;
    }

    public String pedirNombre() {
        System.out.print("Ingrese su nombre: ");
        return scanner.nextLine();
    }
}
