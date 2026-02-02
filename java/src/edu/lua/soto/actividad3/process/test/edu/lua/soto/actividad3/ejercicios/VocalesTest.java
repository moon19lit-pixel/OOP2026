package edu.lua.soto.actividad3.ejercicios;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
public class VocalesTest {
    @Test
    public void testContarVocales() {
        assertEquals(4, Vocales.contarVocales("Telefono"));
        assertEquals(2,Vocales.contarVocales("Ayer"));
        assertEquals(0, Vocales.contarVocales("bcdfg"));
        assertEquals(2, Vocales.contarVocales("AE"));
    }
}
