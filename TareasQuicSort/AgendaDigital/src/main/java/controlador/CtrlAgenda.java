/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import funcion.QuickSort;
import modelo.Agenda;
import vista.AgendaForm;
import vista.AgendaView;

/**
 *
 * @author cdavi
 */
public class CtrlAgenda {
    AgendaView agendaView;
    AgendaForm agendaForm;
    CtrlAgendaForm ctrlAgendaFom;
    ArrayList<Agenda> datos;

    public CtrlAgenda(AgendaView agendaView) {
        this.agendaView = agendaView;
        this.datos = new ArrayList<>();

        estiloTabla();
        datosPorDefecto();
        mostrarTabla();

        this.agendaView.getBtnAgregar().addActionListener(e -> {
            this.agendaForm = new AgendaForm();
            this.ctrlAgendaFom = new CtrlAgendaForm(this, agendaForm);
            agendaForm.setVisible(true);
        });

        this.agendaView.getBtnOrdenar().addActionListener(e -> {
            if (datos.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay datos para ordenar");
                return;
            }
            new QuickSort().quickSort(datos, 0, datos.size() - 1);
            mostrarTabla();
        });
    }

    private void estiloTabla() {
        this.agendaView.getJtContenido().getTableHeader().setBackground(new Color(0, 153, 255));
        this.agendaView.getJtContenido().getTableHeader().setForeground(Color.WHITE);
        this.agendaView.getJtContenido().setRowHeight(26);

        this.agendaView.getJtContenido().setShowGrid(false);
    }

    private void datosPorDefecto() {
        datos.add(new Agenda("Juan", "71234567", "juan@gmail.com"));
        datos.add(new Agenda("David", "70193584", "david@gmail.com"));
        datos.add(new Agenda("Zavala", "61884207", "zavala@gmail.com"));
        datos.add(new Agenda("Ana", "65039142", "ana@gmail.com"));
    }

    public void mostrarTabla() {
        DefaultTableModel modeloTabla = new DefaultTableModel();
        String[] title = { "Nombre", "Telefono", "Correo" };
        modeloTabla.setColumnIdentifiers(title);

        datos.forEach(dato -> {
            Object[] obj = {
                    dato.getNombre(),
                    dato.getNumero(),
                    dato.getCorreo()
            };

            modeloTabla.addRow(obj);

        });

        this.agendaView.getJtContenido().setModel(modeloTabla);
    }

}
