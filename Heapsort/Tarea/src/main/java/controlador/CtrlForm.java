package controlador;

import java.awt.Color;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import heapsort.HeapSort;
import modelo.Producto;
import vista.FormProducto;
import vista.ProducAgregados;

public class CtrlForm {
    private FormProducto formProducto;
    private ProducAgregados producAgregados;
    private ArrayList<Producto> datos;

    public CtrlForm(FormProducto formProducto) {
        this.formProducto = formProducto;
        this.datos = new ArrayList<>();

        this.formProducto.setLocationRelativeTo(null);
        llenarCombo();

        this.formProducto.getBtnAgregar().addActionListener(e -> {
            llenarDatos();
            this.formProducto.getTxtCodigo().setText("");
            this.formProducto.getTxtNombre().setText("");
        });

        this.formProducto.getBtnProductos().addActionListener(e -> {
            if (datos.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay datos Para mostrar", "Sin Datos",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            new HeapSort().heapSortObj(datos);
            this.producAgregados = new ProducAgregados(formProducto, false);
            producAgregados.setVisible(true);

            producAgregados.setLocationRelativeTo(null);

            this.producAgregados.getJtProduc().getTableHeader().setBackground(new Color(0, 153, 255));
            this.producAgregados.getJtProduc().getTableHeader().setForeground(Color.white);
            this.producAgregados.getJtProduc().setRowHeight(26);
            mostrarTabla();
        });

    }

    private void llenarCombo() {
        this.formProducto.getCbClasificacion().removeAllItems();

        String[] clasificacion = { "Consumo", "Limpieza", "Electrodomestico", "Otros" };

        for (int i = 0; i < clasificacion.length; i++) {
            this.formProducto.getCbClasificacion().addItem(clasificacion[i]);
        }
    }

    private void llenarDatos() {
        String codigo = this.formProducto.getTxtCodigo().getText();
        String nombre = this.formProducto.getTxtNombre().getText();
        String clasificacion = this.formProducto.getCbClasificacion().getSelectedItem().toString();

        if (this.formProducto.getTxtCodigo().getText().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El codigo no puede estar vacion", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (this.formProducto.getTxtNombre().getText().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nombre no puede estar vacion", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Producto p = new Producto(codigo, nombre, clasificacion);

        datos.add(p);

        JOptionPane.showMessageDialog(null, "Producto Agregado correctamente", "Exito",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarTabla() {
        DefaultTableModel modelo = new DefaultTableModel();
        String[] titulos = { "Codigo", "Nombre", "Clasificacion" };
        modelo.setColumnIdentifiers(titulos);

        datos.forEach(dato -> {
            Object[] obj = {
                    dato.getCodigo(),
                    dato.getNombre(),
                    dato.getClasificacion()
            };
            modelo.addRow(obj);
        });

        this.producAgregados.getJtProduc().setModel(modelo);
    }

}
