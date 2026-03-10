/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Modelo;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;


public class NotaModeloTest {
    private NotaModelo estudiante;
    
    // Se ejecuta antes de cada prueba
    @Before
    public void setUp() {
        estudiante = new NotaModelo("Juan", 22000, 4.0, 3.0, 3.5);
    }

    // Prueba el cálculo de desarrollo
    @Test
    public void testCalcularDesarrollo() {
        double esperado = (4.0 + 3.0) / 2;
        assertEquals(esperado, estudiante.calcularDesarrollo(), 0.001);
    }
    
    // Prueba si aprueba correctamente
    @Test
    public void testCalculoDefinitiva() {
        double desarrollo = (4.0 + 3.0) / 2; // 3.5
        double esperado = (desarrollo * 0.55) + (3.5 * 0.45);
        assertEquals(esperado, estudiante.calculo(), 0.001);
    }

    
    @Test
    public void testObtenerResultadoAprueba() {
        NotaModelo est = new NotaModelo("Ana", 22001, 4.5, 4.5, 4.0);
        assertEquals("SI APRUEBA", est.obtenerResultado());
    }

    @Test
    public void testObtenerResultadoNoAprueba() {
        NotaModelo est = new NotaModelo("Pedro", 22002, 2.0, 2.0, 2.0);
        assertEquals("NO APRUEBA", est.obtenerResultado());
    }

    @Test
    public void testValidarDatosCorrectos() {
        assertTrue(estudiante.validar());
    }

    @Test
    public void testValidarCodigoIncorrecto() {
        NotaModelo est = new NotaModelo("Luis", 20000, 4.0, 4.0, 4.0);
        assertFalse(est.validar());
    }

    @Test
    public void testValidarNotasFueraRango() {
        NotaModelo est = new NotaModelo("Carlos", 22003, 6.0, 4.0, 4.0);
        assertFalse(est.validar());
    }
}
    
