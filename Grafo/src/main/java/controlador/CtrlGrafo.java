/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import modelo.Grafo;
import modelo.Vertice;
import vista.VistaGrafo;

/**
 *
 * @author cdavi
 */
public class CtrlGrafo {
    VistaGrafo frmGrafo;
    Grafo grafito;
    DefaultTableModel modelo;

    public CtrlGrafo() {

        frmGrafo = new VistaGrafo();
        this.frmGrafo.setVisible(true);
        grafito = new Grafo<>();

        onClickPanelGrafo();
        onClickCrearArco();
        onClickMartrizDeAdyacencia();
        onClickBotonPesos();
        onClickBotonMatrizDeCaminos();
        onClickBotonProfundidad();
        onClickBotonAnchura();
        onClickBotonFloyWarshall();
        onClickBotonDijkstra();
        onClickBotonPrim();
        onClickBotonKruskal();
    }

    private void onClickPanelGrafo() {
        this.frmGrafo.panelGrafo.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (e.getSource() == frmGrafo.panelGrafo) {
                    int posX = e.getX();
                    int posY = e.getY();

                    String v;

                    do {
                        v = JOptionPane.showInputDialog("Verice");
                    } while (v.equals(""));

                    Vertice nuevoV = new Vertice(v, posX, posY);

                    if (grafito.insertar(nuevoV)) {
                        dibujarVertice(nuevoV);
                        llenarCombo();
                    }
                }
            }

        });
    }

    private void onClickCrearArco() {
        this.frmGrafo.btnCrearArco.addActionListener((e) -> {
            Vertice origen = grafito.leerVertice(this.frmGrafo.cbOrigen.getSelectedItem().toString());
            Vertice destino = grafito.leerVertice(this.frmGrafo.cbDestino.getSelectedItem().toString());

            if (origen != null && destino != null) {
                boolean arco = grafito.crearArco(origen, destino);

                if (arco) {
                    restaurarArcos(origen, destino);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Seleccione Origen y Destino");
            }
        });
    }

    public void dibujarVertice(Vertice v) {
        this.frmGrafo.panelGrafo.getGraphics().setColor(Color.BLACK);
        this.frmGrafo.panelGrafo.getGraphics().fillOval(v.getX(), v.getY(), 15, 15);
        this.frmGrafo.panelGrafo.getGraphics().setColor(Color.BLUE);

        Font fuente = new Font("Arial", Font.BOLD, 16);
        this.frmGrafo.panelGrafo.getGraphics().setFont(fuente);
        this.frmGrafo.panelGrafo.getGraphics().drawString(v.toString(), v.getX(), v.getY());

    }

    private void llenarCombo() {
        this.frmGrafo.cbOrigen.removeAllItems();
        this.frmGrafo.cbDestino.removeAllItems();

        this.frmGrafo.cbOrigen.addItem("Origen");
        this.frmGrafo.cbDestino.addItem("Destino");

        for (Object x : grafito.getVertices()) {
            Vertice obj = (Vertice) x;
            this.frmGrafo.cbOrigen.addItem(obj.toString());
            this.frmGrafo.cbDestino.addItem(obj.toString());

        }

    }

    private void restaurarArcos(Vertice origen, Vertice destino) {

        if (origen != destino) {
            dibujarArco(origen, destino);
        } else {
            dibujarCirculo(origen);
        }

        if (grafito.isDirigido() && origen != destino) {

            dibujarFlecha(origen.getX(), origen.getY(), destino.getX(), destino.getY());
        }

    }

    public void dibujarArco(Vertice origen, Vertice destino) {
        ((Graphics2D) this.frmGrafo.panelGrafo.getGraphics()).setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        ((Graphics) this.frmGrafo.panelGrafo.getGraphics())
                .drawLine(origen.getX(), origen.getY(), destino.getX() + 10, destino.getY() + 10);
    }

    public void dibujarCirculo(Vertice origen) {
        this.frmGrafo.panelGrafo.getGraphics().drawOval(origen.getX() - 20, origen.getY() - 5, 25, 25);
    }

    public void onClickMartrizDeAdyacencia() {
        this.frmGrafo.btnMady.addActionListener((e) -> {
            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("V");
            for (Object x : grafito.getVertices()) {
                modelo.addColumn(x);
            }

            for (int i = 0; i < grafito.getVertices().size(); i++) {
                Object arreglo[] = new Object[grafito.getVertices().size() + 1];
                for (int j = 0; j < grafito.getVertices().size(); j++) {
                    arreglo[0] = ((Vertice) grafito.getVertices().get(i)).getV();
                    arreglo[j + 1] = grafito.getMatrizAdy()[i][j];

                }

                modelo.addRow(arreglo);
            }

            this.frmGrafo.tabla.setModel(modelo);

        });
    }

    public void onClickBotonPesos() {
        this.frmGrafo.btnPesos.addActionListener(e -> {
            grafito.agregarPesos();
        });
    }

    public void onClickBotonMatrizDeCaminos() {
        this.frmGrafo.btnMCaminos.addActionListener(e -> {
            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("V");
            for (Object x : grafito.getVertices()) {
                modelo.addColumn(x);
            }

            for (int i = 0; i < grafito.getVertices().size(); i++) {
                Object arreglo[] = new Object[grafito.getVertices().size() + 1];
                for (int j = 0; j < grafito.getVertices().size(); j++) {
                    arreglo[0] = ((Vertice) grafito.getVertices().get(i)).getV();
                    if (grafito.getMatrizCamino()[i][j] < 10000) {
                        arreglo[j + 1] = grafito.getMatrizCamino()[i][j];
                        pintarPeso((Vertice) grafito.getVertices().get(i),
                                (Vertice) grafito.getVertices().get(j),
                                grafito.getMatrizCamino()[i][j]);

                    } else {
                        arreglo[j + 1] = "∞";
                    }

                }

                modelo.addRow(arreglo);
            }

            this.frmGrafo.tabla.setModel(modelo);
        });
    }

    private void pintarPeso(Vertice origen, Vertice destino, int peso) {
        if (origen != destino) {
            Graphics2D g = (Graphics2D) this.frmGrafo.panelGrafo.getGraphics();

            int x = (origen.getX() + destino.getX() + 10) / 2;
            int y = (origen.getY() + destino.getY() + 10) / 2;

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString(String.valueOf(peso), x, y);
        }
    }

    public void onClickBotonProfundidad() {
        this.frmGrafo.btnProfundidad.addActionListener(e -> {
            this.frmGrafo.textArea.setText("");
            for (int i = 0; i < grafito.recorridoProfundidad().size(); i++) {
                this.frmGrafo.textArea.append(" " +
                        grafito.recorridoProfundidad().get(i) + "");
            }
        });
    }

    public void onClickBotonAnchura() {
        this.frmGrafo.btnAnchura.addActionListener(e -> {
            this.frmGrafo.textArea.setText("");
            for (int i = 0; i < grafito.recorridoAnchura().size(); i++) {
                this.frmGrafo.textArea.append(" " +
                        grafito.recorridoAnchura().get(i) + "");
            }
        });
    }

    public void onClickBotonFloyWarshall() {
        this.frmGrafo.btnFloyWarshall.addActionListener((e) -> {
            this.frmGrafo.textArea.setText("");
            int[][] matriz = grafito.floydWarshall();
            StringBuilder sb = new StringBuilder();
            StringBuilder sv = new StringBuilder();
            sv.append("   ");
            for (Object x : grafito.getVertices()) {
                sv.append(x.toString()).append("  ");
            }
            for (int f = 0; f < grafito.getVertices().size(); f++) {
                sb.append("\n").append(grafito.getVertices().get(f).toString()).append("  ");
                for (int c = 0; c < grafito.getVertices().size(); c++) {
                    sb.append(matriz[f][c]).append("  ");
                }
            }
            this.frmGrafo.textArea.append(sv.toString());
            this.frmGrafo.textArea.append(sb.toString());
        });
    }

    public void onClickBotonDijkstra() {
        this.frmGrafo.btnDijkstra.addActionListener((e) -> {
            this.frmGrafo.textArea.setText("");
            Vertice ori = grafito.leerVertice((String) this.frmGrafo.cbOrigen.getSelectedItem());
            int[] distancias = grafito.dijkstra(ori);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < grafito.getVertices().size(); i++) {
                sb.append(ori)
                        .append(" --> ")
                        .append(grafito.getVertices().get(i)).append(" : ")
                        .append(distancias[i] == 10000 ? "∞" : distancias[i])
                        .append("\n");
            }
            this.frmGrafo.textArea.append(sb.toString());
        });
    }

    public void onClickBotonPrim() {
        this.frmGrafo.btnPrim.addActionListener((e) -> {
            this.frmGrafo.textArea.setText("");
            ArrayList<Vertice[]> arbolMinimo = grafito.prim();
            StringBuilder sb = new StringBuilder();
            int total = 0;
            for (Vertice[] arco : arbolMinimo) {
                int i = grafito.getVertices().indexOf(arco[0]);
                int j = grafito.getVertices().indexOf(arco[1]);
                int peso = grafito.getMatrizCamino()[i][j];
                sb.append(arco[0]).append(" --> ")
                        .append(arco[1]).append("  peso: ")
                        .append(peso).append("\n");
                total += peso;
            }
            sb.append("\nCosto Total: ").append(total);
            this.frmGrafo.textArea.append(sb.toString());
            dibujarPrimMinimo(arbolMinimo);
        });
    }

    public void dibujarPrimMinimo(ArrayList<Vertice[]> arbol) {
        Graphics2D g = (Graphics2D) this.frmGrafo.panelGrafo.getGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Resaltar arcos del árbol mínimo en verde y grueso
        g.setColor(Color.GREEN);
        g.setStroke(new BasicStroke(3));
        for (Vertice[] arco : arbol) {
            Vertice org = arco[0];
            Vertice des = arco[1];
            // Dibujar arco resaltado
            g.drawLine(org.getX(), org.getY(), des.getX() + 10, des.getY() + 10);
        }
    }

    public void onClickBotonKruskal() {
        this.frmGrafo.btnKruskal.addActionListener((e) -> {
            this.frmGrafo.textArea.setText("");
            ArrayList<Vertice[]> arbolMinimo = grafito.kruskal();
            StringBuilder sb = new StringBuilder();
            int total = 0;
            for (Vertice[] arco : arbolMinimo) {
                int i = grafito.getVertices().indexOf(arco[0]);
                int j = grafito.getVertices().indexOf(arco[1]);
                int peso = grafito.getMatrizCamino()[i][j];
                sb.append(arco[0]).append(" --> ")
                        .append(arco[1]).append("  peso: ")
                        .append(peso).append("\n");
                total += peso;
            }
            sb.append("\nCosto Total: ").append(total);
            this.frmGrafo.textArea.append(sb.toString());
            // dibujarPrimMinimo(arbolMinimo);
        });
    }

    public void dibujarFlecha(int x1, int y1, int x2, int y2) {
        Point punto1 = new Point(x1, y1);
        Point punto2 = new Point(x2, y2);
        double angulo = 0.0, distancia = 0.0;
        double tx, ty;
        int dist = 15;
        ty = -(punto1.y - punto2.y) * 1.0;
        tx = (punto1.x - punto2.x) * 1.0;
        angulo = Math.atan(ty / tx); // para poner un ángulo
        if (tx < 0) {
            angulo += Math.PI;
        }

        Point p1 = new Point(), p2 = new Point(), punto = punto2;
        distancia = 15.0;
        p1.x = (int) (punto.x + dist * Math.cos(angulo - Math.toRadians(distancia)));
        p1.y = (int) (punto.y - dist * Math.sin(angulo - Math.toRadians(distancia)));
        p2.x = (int) (punto.x + dist * Math.cos(angulo + Math.toRadians(distancia)));
        p2.y = (int) (punto.y - dist * Math.sin(angulo + Math.toRadians(distancia)));
        ((Graphics2D) this.frmGrafo.panelGrafo.getGraphics())
                .setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
        BasicStroke stroke = new BasicStroke(2);
        ((Graphics2D) this.frmGrafo.panelGrafo.getGraphics()).setStroke(stroke);
        this.frmGrafo.panelGrafo.getGraphics().drawLine(p1.x + 10,
                p1.y + 10, punto.x + 10, punto.y + 10);
        this.frmGrafo.panelGrafo.getGraphics().drawLine(p2.x + 10,
                p2.y + 10, punto.x + 10, punto.y + 10);
    }
}
