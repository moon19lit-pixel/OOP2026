package edu.lua.soto.actividad3.ejercicios;
import java.util.List;


public class ListaPares {
    public static void main(String[] args) {
     //Se crea la lista de ejemplo//
    List<Integer> numeros = List.of(3, 4, 5, 7, 6);
    //se llama al metodo//

    int totalPares = contarPares(numeros);
        System.out.println("Cantidad de números pares: " + totalPares);
}
public static int contarPares(List<Integer> lista) { //Espacio donde el metodo reciba la info para trabajar//
    int contador = 0; //Aqui se guarda cuantos pares se encontraron//
    for (Integer num : lista) { //bucle for-each//

        if (num % 2 == 0) { //si el residuo de dividir entre 2 es 0 es par//
            contador++; //se suma al contador//
        }
    }
    return contador; //devolvemos el resultado final//
    //envia el valor final al contador hacia dond se llamó el metodo//
}


}
