package controlador;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JOptionPane;

import java.awt.Color;

import arbol.ArbolBinarioBusqueda;
import vista.Vista;

public class CtrlArbol {
    private Vista vista;
    private ArbolBinarioBusqueda ab;

    public CtrlArbol(Vista vista) {
        this.vista = vista;
        this.ab = new ArbolBinarioBusqueda<>();

        this.vista.getTxtDatos().addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (vista.getTxtDatos().getText().equals("1, 2, 3")) {
                    vista.getTxtDatos().setText("");
                    vista.getTxtDatos().setForeground(new Color(0, 0, 0));
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (vista.getTxtDatos().getText().isEmpty()) {
                    vista.getTxtDatos().setText("1, 2, 3");
                    vista.getTxtDatos().setForeground(new Color(170, 170, 170));
                }
            }
        });

        this.vista.getBtnCalcular().addActionListener(e -> {
            datos();
        });

        this.vista.getBtnLimpiar().addActionListener(e -> {
            limpiar();
        });
    }

    private void datos() {
        if (this.vista.getTxtDatos().getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se pudo crear el arbol");
            return;
        }

        if (!validarCampo(this.vista.getTxtDatos().getText())) {
            JOptionPane.showMessageDialog(null, "Cumpla con el formato",
                    "ERROR", JOptionPane.ERROR_MESSAGE);
            limpiar();
            return;
        }

        String[] datos = this.vista.getTxtDatos().getText().split(",");

        for (int i = 0; i < datos.length; i++) {
            ab.insertar(Integer.valueOf(datos[i].trim()));
        }

        mostrarInfo();
    }

    private void mostrarInfo() {
        this.vista.getTxtPeso().setText(String.valueOf(ab.peso()));
        this.vista.getTxtAltura().setText(String.valueOf(ab.altura()));
        this.vista.getTxtLongitud().setText(String.valueOf(ab.calcularLongitud()));
        this.vista.getTxtImpares().setText(String.valueOf(ab.cantidadImpares()));
        this.vista.getTxtMayor().setText(String.valueOf(ab.mayor()));
        this.vista.getTxtMenor().setText(String.valueOf(ab.menor()));
        this.vista.getTxtSuma().setText(String.valueOf(ab.obtenerSumaDerecha()));

        ArrayList padres = ab.padreDosHijos();
        ArrayList rama = ab.obtenerRamaMasLarga();

        String padresTxt;
        String ramaTxt;

        if (padres.isEmpty()) {
            padresTxt = "Ninguno";
        }

        else if (padres.size() == 1) {
            padresTxt = String.valueOf(padres.get(0));
        } else {
            StringBuilder sb = new StringBuilder();
            padres.forEach(dato -> {
                if (sb.length() > 0)
                    sb.append(" -> ");
                sb.append(dato);
            });
            padresTxt = sb.toString();
        }

        this.vista.getTxtPadre().setText(padresTxt);

        if (rama.size() == 1) {
            ramaTxt = String.valueOf(rama.get(0));
        } else {
            StringBuilder sb = new StringBuilder();
            rama.forEach(dato -> {
                if (sb.length() > 0)
                    sb.append(" -> ");
                sb.append(dato);
            });
            ramaTxt = sb.toString();
        }

        this.vista.getTxtRama().setText(ramaTxt);
    }

    private void limpiar() {
        this.ab.limpiar();
        this.vista.getTxtDatos().setText("1, 2, 3");
        this.vista.getTxtDatos().setForeground(new Color(170, 170, 170));
        this.vista.getTxtPeso().setText("---------");
        this.vista.getTxtAltura().setText("---------");
        this.vista.getTxtLongitud().setText("---------");
        this.vista.getTxtImpares().setText("---------");
        this.vista.getTxtMayor().setText("---------");
        this.vista.getTxtMenor().setText("---------");
        this.vista.getTxtSuma().setText("---------");
        this.vista.getTxtPadre().setText("---------");
        this.vista.getTxtRama().setText("---------");
    }

    private boolean validarCampo(String correo) {
        String regex = "^\\d+(,\\s*\\d+)*$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(correo);
        return matcher.matches();
    }
}
