/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arboles;

import controlador.CtrlArbol;
import vista.Vista;

/**
 *
 * @author cdavi
 */
public class Arboles {

    public static void main(String[] args) {
        Vista vista = new Vista();
        CtrlArbol ctrlArbol = new CtrlArbol(vista);
        vista.setVisible(true);
    }
}
