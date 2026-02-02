package edu.lua.soto.actividad2.ui;
import edu.lua.soto.actividad2.process.*;
import java.util.Scanner;

public class CLI {
    /**
     * Método principal de la calculadora.
     * Pide datos al usuario y ejecuta la operación seleccionada.
     */
    public void iniciar() {

        Scanner sc = new Scanner(System.in);
        // Solicitar números
        System.out.print("Ingresa el primer número: ");
        int num1 = sc.nextInt();

        System.out.print("Ingresa el segundo número: ");
        int num2 = sc.nextInt();

        System.out.println("\nElige una operación:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        System.out.println("5. Módulo");
        System.out.println("6. Potencia");
        System.out.println("7. Logaritmo");
        System.out.println("8. Raíz cuadrada");

        System.out.print("Opción: ");
        int opcion = sc.nextInt();

        int resultado = 0;
        // Selección de operación
        if (opcion == 1) {
            resultado = new Suma().realizarOperacion(num1, num2);
        }
        else if (opcion == 2) {
            resultado = new Resta().realizarOperacion(num1, num2);
        }
        else if (opcion == 3) {
            resultado = new Multi().realizarOperacion(num1, num2);
        }
        else if (opcion == 4) {
            resultado = new Division().realizarOperacion(num1, num2);
        }
        else if (opcion == 5) {
            resultado = new Modulo().realizarOperacion(num1, num2);
        }
        else if (opcion == 6) {
            resultado = new Potencia().realizarOperacion(num1, num2);
        }
        else if (opcion == 7) {
            resultado = new Logaritmo().realizarOperacion(num1, num2);
        }
        else if (opcion == 8) {
            resultado = new Raiz().realizarOperacion(num1, num2);
        }
        else {
            System.out.println("Opción no válida");
            return;
        }

        System.out.println("\nResultado: " + resultado);
    }
}
