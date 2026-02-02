package edu.lua.soto.actividad3.ejercicios;

public class Palindromos {
    public static void main(String[] args) {
            String frase = "Luz azul";
            System.out.println("Original: " + frase);
            System.out.println("¿Es palíndromo? " + esPalindromo(frase));
        }
    public static boolean esPalindromo(String fraseOriginal) {

        String fraseMin = fraseOriginal.toLowerCase().replace(" ", "");
        //lo convierte en minuscula la palabra original y busca los espacios en blanco y los borra//

        int izquierda = 0;
        int derecha = fraseMin.length() - 1;// nos dice cuantas letras tiene la palabra, por ejemplo si tiene 10, su posicion es de 0 a 9//


        while (izquierda < derecha) { //mientras las flechas no se crucen el ciclo sigue//
            if (fraseMin.charAt(izquierda) != fraseMin.charAt(derecha)) {
                return false;
            }
            izquierda++; //la flecha izquiera se mueve a la derecha//
            derecha--; //la flecha derecha se mueve a la izquierda//
        }

        return true;

    }
}
