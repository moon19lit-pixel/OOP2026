package edu.lua.soto.actividad3.ejercicios;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PalindromosTest {

    @Test
    void esPalindromo() {
        assertTrue(Palindromos.esPalindromo("Luz azul"));
    }
    @Test
    void testEsPalindromoFalso() {
        assertFalse(Palindromos.esPalindromo("Hola mundo"));
    }

}