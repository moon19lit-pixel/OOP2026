package edu.lua.soto.actividad3.ejercicios;
import java.util.List;
import java.util.ArrayList;
public class Vocales {
    public static void main(String[] args) {
    String palabra= ("Luna");
    int resultado= contarVocales(palabra);
    System.out.println("La palabra " + palabra + " tiene " + resultado + " vocales.");

    }


     public static int contarVocales(String palabra){
        int contador=0;
        String palabraMin= palabra.toLowerCase();
        for (int i = 0; i < palabraMin.length(); i++) { //la varible i que recorre cada letra de la palabra//
            //mientras i sea menor que los caracteres de la palabra el ciclo sigue//
        char letra = palabraMin.charAt(i); //obtiene el caracter de la posicion i de la palabra//

        if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') { //aqui se uso el operador or, esto sirve para saber si la letra actual es una vocal//

            contador++; //si en caso que la letra si sea vocal se suma 1 al contador//
        }
     }
     return contador;
}

}