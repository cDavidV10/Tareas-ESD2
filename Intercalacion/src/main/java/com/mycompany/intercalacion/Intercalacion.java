/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.intercalacion;

import controlador.ControlProducto;
import vista.Vista;

/**
 *
 * @author cdavi
 */
public class Intercalacion {

    public static void main(String[] args) {

        Vista vista = new Vista();
        ControlProducto control = new ControlProducto(vista);
        vista.setVisible(true);

    }
}
