/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.time.LocalDate;
import java.time.Month;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import modelo.Empleado;
import vista.FormEmpleado;

/**
 *
 * @author cdavi
 */
public class CtrlForm {

    private static String MESES[] = {
            "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
            "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    };
    private FormEmpleado form;
    private CtrlEmpleados ctrlEmpleado;
    private Empleado empleado;
    private LocalDate hoy;

    public CtrlForm(FormEmpleado form, CtrlEmpleados ctrlEmpleado) {
        this.form = form;
        this.ctrlEmpleado = ctrlEmpleado;
        this.hoy = LocalDate.now();

        form.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        form.setLocation(125, 100);
        form.getComboYear().addActionListener(e -> {

            actualizarMeses();
        });

        form.getComboMes().addActionListener(e -> {

            actualizarDia();
        });

        actualizarMeses();

        onClickBtnEnviar();
    }

    private void onClickBtnEnviar() {
        this.form.getBtnEnviar().addActionListener(e -> {
            if (form.getTxtNombre().getText().isEmpty() || form.getTxtSalario().getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Los campos no pueden ir vacios");
                return;
            }

            String nombre = form.getTxtNombre().getText();
            double salario = Double.parseDouble(form.getTxtSalario().getText());
            int dia = Integer.parseInt(form.getComboDia().getSelectedItem().toString());
            int mes = mesSelectCombo((String) form.getComboMes().getSelectedItem());
            int year = Integer.parseInt(form.getComboYear().getSelectedItem().toString());

            empleado = new Empleado(nombre, salario, LocalDate.of(year, mes, dia));

            this.ctrlEmpleado.datos.add(empleado);

            this.ctrlEmpleado.mostrarTabla();
            form.dispose();
        });

    }

    private void actualizarMeses() {
        String yearSelect = (String) form.getComboYear().getSelectedItem();
        String mesSelect = (String) form.getComboMes().getSelectedItem();
        int year = (yearSelect != null) ? Integer.parseInt(yearSelect) : hoy.getYear();

        int limiteMes = (year != hoy.getYear()) ? 12 : hoy.getMonthValue();
        int mesPrev = mesSelectCombo(mesSelect);
        form.getComboMes().removeAllItems();
        for (int i = 1; i <= limiteMes; i++) {
            form.getComboMes().addItem(MESES[i - 1]);
        }

        if (mesPrev == limiteMes) {
            form.getComboMes().setSelectedItem(MESES[mesPrev - 1]);
        }

        actualizarDia();
    }

    private void actualizarDia() {
        String yearSelect = (String) form.getComboYear().getSelectedItem();
        String mesSelect = (String) form.getComboMes().getSelectedItem();
        int year = (yearSelect != null) ? Integer.parseInt(yearSelect) : hoy.getYear();
        int mes = mesSelectCombo(mesSelect);

        int limiteDia;

        if (year == hoy.getYear() && mes == hoy.getMonthValue()) {
            limiteDia = hoy.getDayOfMonth();
        } else {
            limiteDia = LocalDate.of(year, mes, 1).lengthOfMonth();
        }
        form.getComboDia().removeAllItems();
        for (int i = 1; i <= limiteDia; i++) {
            form.getComboDia().addItem(String.valueOf(i));
        }
    }

    private int mesSelectCombo(String mes) {

        if (mes == null) {
            return 1;
        }
        for (int i = 0; i < MESES.length; i++) {
            if (MESES[i].equalsIgnoreCase(mes.trim())) {
                return i + 1;
            }
        }

        return 1;
    }

}
