/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.agendadigital;

import controlador.CtrlAgenda;
import vista.AgendaView;

/**
 *
 * @author cdavi
 */
public class AgendaDigital {

    public static void main(String[] args) {
        AgendaView view = new AgendaView();
        CtrlAgenda ctrl = new CtrlAgenda(view);

        view.setVisible(true);
    }
}
