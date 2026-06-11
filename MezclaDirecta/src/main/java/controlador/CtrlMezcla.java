package controlador;

import java.awt.Color;
import java.util.ArrayList;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import mezcla.Mezcla;
import modelo.Producto;
import vista.Vista;

public class CtrlMezcla {
    private Vista vista;

    private ArrayList<Producto> datos;
    private ArrayList<Producto> resultado;

    public CtrlMezcla(Vista vista) {
        this.vista = vista;
        datos = new ArrayList<>();
        resultado = new ArrayList<>();

        estiloTabla();
        String ruta = "./datos.txt";
        Mezcla.mezcla(ruta, Producto::objetProducto, datos, new ArrayList<>());
        mostrarTabla(vista.getJtDatos(), datos);

        this.vista.getBtnOrdenar().addActionListener(e -> {
            Mezcla.mezcla(ruta, Producto::objetProducto, datos, resultado);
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

    private void mostrarTabla(JTable tabla, ArrayList<Producto> info) {
        DefaultTableModel modelo = new DefaultTableModel();
        String[] titulos = { "Codigo", "Nombre", "Precio", "Cantidad" };
        modelo.setColumnIdentifiers(titulos);

        info.forEach(dato -> {
            Object[] obj = {
                    dato.getCodigo(),
                    dato.getNombre(),
                    String.format("$%.2f", dato.getPrecio()),
                    dato.getCantidad()
            };

            modelo.addRow(obj);

        });

        tabla.setModel(modelo);
    }

}
