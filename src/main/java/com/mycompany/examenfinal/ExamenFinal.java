/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examenfinal;

import Controlador.NotaControlador;
import Vista.NotaVista;

public class ExamenFinal {

    public static void main(String[] args) {
      // 1. Crear la Vista
        NotaVista vista = new NotaVista();
        
        // 2. Crear el Controlador y pasarle la Vista
        NotaControlador controlador = new NotaControlador(vista);
        
        // 3. Iniciar la aplicación
        controlador.iniciar();
    }
}
