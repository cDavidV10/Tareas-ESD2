/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.listaempleados;

import controlador.CtrlEmpleados;
import vista.VistaEmpleados;

/**
 *
 * @author cdavi
 */
public class ListaEmpleados {

    public static void main(String[] args) {

        VistaEmpleados interfaz = new VistaEmpleados();
        CtrlEmpleados ctrl = new CtrlEmpleados(interfaz);
        interfaz.setVisible(true);
    }
}
