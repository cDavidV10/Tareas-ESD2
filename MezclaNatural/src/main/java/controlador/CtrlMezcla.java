package controlador;

import java.awt.Color;
import java.util.ArrayList;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import mezcla.Mezcla;
import modelo.Empleado;
import vista.Vista;

public class CtrlMezcla {
    private Vista vista;

    private ArrayList<Empleado> datos;
    private ArrayList<Empleado> resultado;

    public CtrlMezcla(Vista vista) {
        this.vista = vista;
        datos = new ArrayList<>();
        resultado = new ArrayList<>();

        estiloTabla();
        String ruta = "./datos.txt";
        Mezcla.natural(ruta, Empleado::objEmpleado, datos, new ArrayList<>());
        mostrarTabla(vista.getJtDatos(), datos);

        this.vista.getBtnOrdenar().addActionListener(e -> {
            Mezcla.natural(ruta, Empleado::objEmpleado, datos, resultado);
            mostrarTabla(vista.getJtOrden(), resultado);
        });
    }

    private void estiloTabla() {
        this.vista.getJtDatos().getTableHeader().setBackground(new Color(0, 153, 255));
        this.vista.getJtDatos().getTableHeader().setForeground(Color.WHITE);
        this.vista.getJtDatos().setRowHeight(28);

        this.vista.getJtDatos().setShowGrid(false);

        this.vista.getJtOrden().getTableHeader().setBackground(new Color(0, 153, 255));
        this.vista.getJtOrden().getTableHeader().setForeground(Color.WHITE);
        this.vista.getJtOrden().setRowHeight(28);

        this.vista.getJtOrden().setShowGrid(false);
    }

    private void mostrarTabla(JTable tabla, ArrayList<Empleado> info) {
        DefaultTableModel modelo = new DefaultTableModel();
        String[] titulos = { "ID", "DUI", "Nombre", "Telefono", "Correo", "Cargo", "Fecha", "Salario" };
        modelo.setColumnIdentifiers(titulos);

        info.forEach(dato -> {
            Object[] obj = {
                    dato.getId(),
                    dato.getDui(),
                    dato.getNombre(),
                    dato.getTelefono(),
                    dato.getCorreo(),
                    dato.getCargo(),
                    dato.getFechaContrato(),
                    String.format("$%.2f", dato.getSalario())
            };

            modelo.addRow(obj);

        });

        tabla.setModel(modelo);
    }

}
