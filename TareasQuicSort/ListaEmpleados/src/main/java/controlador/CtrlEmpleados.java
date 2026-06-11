/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import funcion.QuickSort;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Empleado;
import vista.FormEmpleado;
import vista.VistaEmpleados;

/**
 *
 * @author cdavi
 */
public class CtrlEmpleados {

    private VistaEmpleados vistaTabla;
    private CtrlForm ctrlForm;
    private FormEmpleado form;
    public ArrayList<Empleado> datos;

    public CtrlEmpleados(VistaEmpleados vistaTabla) {
        this.vistaTabla = vistaTabla;
        this.datos = new ArrayList<>();

        vistaTabla.setLocationRelativeTo(null);
        vistaTabla.getBtnAgregar().addActionListener(e -> {

            this.form = new FormEmpleado();
            ctrlForm = new CtrlForm(form, this);
            form.setVisible(true);
        });

        onClickBtnOrdenar();

        mostrarTabla();
    }

    private void onClickBtnOrdenar() {
        vistaTabla.getBtnOrdenar().addActionListener(e -> {
            if (datos.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay datos para ordenar");
                return;
            }
            new QuickSort().quickSort(datos, 0, datos.size() - 1);
            mostrarTabla();
        });
    }

    public void mostrarTabla() {
        DefaultTableModel modeloTabla = new DefaultTableModel();
        String[] title = { "Nombre", "Salario", "Fecha Ingreso", "Dias Trabajando" };
        modeloTabla.setColumnIdentifiers(title);

        datos.forEach(dato -> {
            Object[] obj = {
                    dato.getNombre(),
                    dato.getSalario(),
                    dato.getFechaIngreso(),
                    dato.diasTrabajo()
            };

            modeloTabla.addRow(obj);

        });

        this.vistaTabla.getTablaDatos().setModel(modeloTabla);
    }
}
