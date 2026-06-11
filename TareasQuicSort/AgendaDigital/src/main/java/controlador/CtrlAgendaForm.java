/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import javax.swing.JOptionPane;

import modelo.Agenda;
import vista.AgendaForm;

/**
 *
 * @author cdavi
 */
public class CtrlAgendaForm {
    CtrlAgenda ctrlAgenda;
    AgendaForm agendaForm;
    Agenda dato;

    public CtrlAgendaForm(CtrlAgenda ctrlAgenda, AgendaForm agendaForm) {
        this.ctrlAgenda = ctrlAgenda;
        this.agendaForm = agendaForm;

        this.agendaForm.getBtnAgregar().addActionListener(e -> {
            enviarDatos();
        });
    }

    private void enviarDatos() {

        if (this.agendaForm.getTxtNombre().getText().isEmpty()
                || this.agendaForm.getTxtTelefono().getText().isEmpty()
                || this.agendaForm.getTxtCorreo().getText().isEmpty()) {

            JOptionPane.showMessageDialog(null, "Los campos no pueden ir vacios");
            return;
        }

        String nombre = this.agendaForm.getTxtNombre().getText().toString();
        String telefono = this.agendaForm.getTxtTelefono().getText().toString();
        String correo = this.agendaForm.getTxtCorreo().getText().toString();

        dato = new Agenda(nombre, telefono, correo);

        this.ctrlAgenda.datos.add(dato);

        this.ctrlAgenda.mostrarTabla();
        this.agendaForm.dispose();

    }

}
