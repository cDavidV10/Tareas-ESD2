/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareaquicksort;

import controlador.CtrlMostrar;
import vista.VistaMostrar;

/**
 *
 * @author cdavi
 */
public class TareaQuickSort {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        VistaMostrar interfaz = new VistaMostrar();
        CtrlMostrar ctrl = new CtrlMostrar(interfaz);
        interfaz.setVisible(true);
        
    }
    
}
