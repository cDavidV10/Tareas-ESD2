/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.Comparator;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Persona;
import tarea.QuickSort;
import vista.FormAgregar;
import vista.VistaMostrar;

/**
 *
 * @author cdavi
 */
public class CtrlMostrar {
    DefaultTableModel tabla;
    VistaMostrar interfazMostrar;
    ArrayList<Persona> data;

    public CtrlMostrar(VistaMostrar interfazMostrar) {
        this.interfazMostrar = interfazMostrar;
        this.data = new ArrayList<>();

        mostrar();
        onClicAgregar();
        onClickOrdenarNombre();
        onClickOrdenarAltura();
    }

    public void mostrar() {
        tabla = new DefaultTableModel();
        String titulos[] = { "Nombre", "Edad", "Altura" };
        tabla.setColumnIdentifiers(titulos);

        data.forEach((o) -> {
            Object obj[] = {
                    o.getNombre(),
                    o.getEdad(),
                    o.getAltura()
            };
            tabla.addRow(obj);
        });

        this.interfazMostrar.getTablaDatos().setModel(tabla);

    }

    private void onClicAgregar() {
        this.interfazMostrar.getBtnAgregar().addActionListener((e) -> {
            FormAgregar form = new FormAgregar();
            CtrlFormAgregar ctrlAgregar = new CtrlFormAgregar(form, this);
            form.setVisible(true);
        });

    }

    public void onClickOrdenarNombre() {
        Comparator<Persona> porNombre = Comparator.comparing(a -> a.getNombre());

        this.interfazMostrar.getBtnNombre().addActionListener((e) -> {
            if (data.size() == 0) {
                JOptionPane.showMessageDialog(null, "No hay datos para ordenar");
                return;
            }
            new QuickSort().quickSort(data, 0, data.size() - 1, porNombre, true);
            mostrar();
        });

    }

    public void onClickOrdenarAltura() {
        Comparator<Persona> porAltura = Comparator.comparing(a -> a.getAltura());

        this.interfazMostrar.getBtnAltura().addActionListener((e) -> {
            if (data.size() == 0) {
                JOptionPane.showMessageDialog(null, "No hay datos para ordenar");
                return;
            }
            new QuickSort().quickSort(data, 0, data.size() - 1, porAltura, false);
            mostrar();
        });

    }

}
