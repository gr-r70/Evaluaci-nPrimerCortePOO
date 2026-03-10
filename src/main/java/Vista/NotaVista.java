/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import javax.swing.JOptionPane;

public class NotaVista {
    
    public int menuInicio(){
       String menu= """
                     MENÚ PRINCIPAL
                     1. Definir Cantidad de Estudiantes 
                     2. Agregar Estudiantes Y Notas
                     3. Resultados Definitivos
                     4. Lista Estudiantes
                     5. Incrementar Nota Desarrollo
                     6. Modificar la Nota de un Estudiante
                     7. Salir
                     
                     Elige una opción:
                     """;
       return Integer.parseInt(JOptionPane.showInputDialog(menu)); 
    }

    public int pedirCantidadEstudiantes() {
        return Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos estudiantes manejará el sistema?"));
    }
    
    public String pedirNombre() {
        return JOptionPane.showInputDialog("Ingrese el nombre del estudiante:");
    }

    public int pedirCodigo() {
        return Integer.parseInt(JOptionPane.showInputDialog("Ingrese el Código código (Número superior a 21000):"));
    }
    
    public double pedirNotaS() {
        return Double.parseDouble(JOptionPane.showInputDialog("Ingrese la Nota de Software (0.0-5.0):"));
    }
    public double pedirNotaH() {
        return Double.parseDouble(JOptionPane.showInputDialog("Ingrese la Nota de Hardware (0.0-5.0):"));
    }
    public double pedirNotaM() {    
        return Double.parseDouble(JOptionPane.showInputDialog("Ingrese la Nota de Matemáticas (0.0-5.0):"));
    }
    
    public double pedirNotaLimite() {
        return Double.parseDouble(JOptionPane.showInputDialog("Ingrese una Nota Limite(0.0-4.9):"));
    }
    
    public double pedirIncrementoDesarrollo() {
        return Double.parseDouble(JOptionPane.showInputDialog("Ingrese un Valor para Incrementar la Nota de Desarrollo (0.0-0.5):"));
    }

    public int pedirBuscarCodigo() {
        return Integer.parseInt(JOptionPane.showInputDialog("Ingrese el Código del Estudiante que Desee Realizar el Cambio de Nota:"));
    }
    
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }
}
