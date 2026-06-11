/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tarea;

import controlador.CtrlForm;
import vista.FormProducto;

/**
 *
 * @author cdavi
 */
public class Tarea {

    public static void main(String[] args) {
        FormProducto formProducto = new FormProducto();
        CtrlForm ctrlForm = new CtrlForm(formProducto);
        formProducto.setVisible(true);
    }
}
