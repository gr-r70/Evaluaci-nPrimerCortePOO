/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Curso {

    private NotaModelo[] estudiantes;
    private int contador;

    // ÚNICO CONSTRUCTOR (como pide el enunciado)
    public Curso(int cantidad) {
        estudiantes = new NotaModelo[cantidad];
        contador = 0;
    }

    public boolean agregarEstudiante(NotaModelo estudiante) {
        if (contador < estudiantes.length) {
            estudiantes[contador] = estudiante;
            contador++;
            return true;
        }
        return false;
    }

    // Método que navega y toma decisiones
    public NotaModelo buscarPorCodigo(int codigo) {
        for (int i = 0; i < contador; i++) {
            if (estudiantes[i].getCodigo() == codigo) {
                return estudiantes[i];
            }
        }
        return null;
    }

    public NotaModelo[] getEstudiantes() {
        return estudiantes;
    }

    public int getContador() {
        return contador;
    }
}

