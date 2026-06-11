/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import intercalacion.Intercalacion;
import modelo.Producto;
import vista.Vista;

/**
 *
 * @author cdavi
 */
public class ControlProducto {

    private Vista vista;
    private ArrayList<Producto> dato1;
    private ArrayList<Producto> dato2;
    private ArrayList<Producto> resultadoS;

    public ControlProducto(Vista vista) {
        this.vista = vista;
        this.dato1 = new ArrayList<>();
        this.dato2 = new ArrayList<>();
        this.resultadoS = new ArrayList<>();

        estiloTabla();
        this.vista.getBtnIntercalar().addActionListener(e -> {
            intercalar();
        });
    }

    public void intercalar() {

        String archivo1 = "./sucursal1.txt";
        String archivo2 = "sucursal2.txt";
        String resultado = "./resultado.txt";

        // ? Le pasomos los arraylista para ver los datos

        Intercalacion.intercalacion(archivo1, archivo2, resultado, Producto::objProducto,
                dato1, dato2, resultadoS);

        mostrarTabla1(this.vista.getJtSucursal1(), dato1);
        mostrarTabla1(this.vista.getJtSucursal2(), dato2);
        mostrarTabla1(this.vista.getJtResultado(), resultadoS);

    }

    private void estiloTabla() {
        this.vista.getJtSucursal1().getTableHeader().setBackground(new Color(0, 153, 255));
        this.vista.getJtSucursal1().getTableHeader().setForeground(Color.WHITE);
        this.vista.getJtSucursal1().setRowHeight(28);

        this.vista.getJtSucursal1().setShowGrid(false);

        this.vista.getJtSucursal2().getTableHeader().setBackground(new Color(0, 153, 255));
        this.vista.getJtSucursal2().getTableHeader().setForeground(Color.WHITE);
        this.vista.getJtSucursal2().setRowHeight(28);

        this.vista.getJtSucursal2().setShowGrid(false);
        this.vista.getJtSucursal1().setShowGrid(false);

        this.vista.getJtResultado().getTableHeader().setBackground(new Color(0, 153, 255));
        this.vista.getJtResultado().getTableHeader().setForeground(Color.WHITE);
        this.vista.getJtResultado().setRowHeight(28);

        this.vista.getJtResultado().setShowGrid(false);
    }

    private void mostrarTabla1(JTable tabla, ArrayList<Producto> datos) {
        DefaultTableModel modeloTabla = new DefaultTableModel();
        String[] title = { "Codigo", "Nombre ", "Precio", "Cantidad" };
        modeloTabla.setColumnIdentifiers(title);

        datos.forEach(dato -> {
            Object[] obj = {
                    dato.getCodigo(),
                    dato.getNombre(),
                    String.format("$%.2f", dato.getPrecio()),
                    dato.getCantidad()
            };

            modeloTabla.addRow(obj);

        });

        tabla.setModel(modeloTabla);

    }

}
