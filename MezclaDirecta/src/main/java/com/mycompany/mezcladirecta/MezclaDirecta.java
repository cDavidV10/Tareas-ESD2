/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mezcladirecta;

import controlador.CtrlMezcla;
import vista.Vista;

/**
 *
 * @author cdavi
 */
public class MezclaDirecta {

    public static void main(String[] args) {
        Vista vista = new Vista();
        CtrlMezcla ctrlMezcla = new CtrlMezcla(vista);
        vista.setVisible(true);
    }
}
