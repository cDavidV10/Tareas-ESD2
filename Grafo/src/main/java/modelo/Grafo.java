/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

import javax.swing.JOptionPane;

/**
 *
 * @author cdavi
 */
public class Grafo<T> {
    ArrayList<Vertice> vertices;
    ArrayList<ArrayList> adyacentes; // ? destinos
    ArrayList<Vertice> marcados;
    int[][] matrizAdy;
    int[][] matrizCamino;
    boolean dirigido;

    public Grafo() {
        this.vertices = new ArrayList<>();
        this.adyacentes = new ArrayList<>();
        this.marcados = new ArrayList<>();
        matrizCamino = new int[50][50];
        matrizAdy = new int[250][250];
        dirigido();
    }

    public void dirigido() {
        String c;
        do {
            c = JOptionPane.showInputDialog("Es dirigido s/");
        } while (c == null);

        c = c.toLowerCase();

        dirigido = (c.equals("s"));

    }

    public boolean insertar(Vertice v) {
        if (!existe(v)) {
            vertices.add(v);
            adyacentes.add(new ArrayList<>());
            return true;
        }

        JOptionPane.showMessageDialog(null, "Ya existe");
        return false;
    }

    private boolean existe(Vertice v) {
        for (Vertice x : vertices) {
            if (v.compareTo(x) == 0) {
                return true;
            }
        }

        return false;
    }

    public boolean crearArco(Vertice origen, Vertice destino) {
        boolean arco;
        arco = insertarArco(origen, destino);

        if (!dirigido) {
            if (origen != destino) {

                arco = insertarArco(destino, origen);
            }
        }

        return arco;
    }

    private boolean insertarArco(Vertice origen, Vertice destino) {
        int index;

        if (existe(origen) && existe(destino)) {
            index = vertices.indexOf(origen);
            if (!existeAdyacente(index, destino)) {
                ArrayList aux = adyacentes.get(index);
                aux.add(destino);
                adyacentes.set(index, aux);
                matrizAdy();
                return true;
            }
        }
        matrizAdy();
        return false;
    }

    private boolean existeAdyacente(int index, Vertice destino) {
        ArrayList aux = adyacentes.get(index);
        return aux.contains(destino);

    }

    public void matrizAdy() {
        for (int i = 0; i < vertices.size(); i++) {
            for (int j = 0; j < vertices.size(); j++) {
                Vertice v = vertices.get(i);
                if (existeAdyacente(j, v)) {
                    this.matrizAdy[i][j] = 1;
                } else {
                    this.matrizAdy[i][j] = 0;

                }
            }
        }
    }

    public void agregarPesos() {
        String captura;
        int distancia;
        for (int i = 0; i < vertices.size(); i++) {
            for (int j = 0; j < vertices.size(); j++) {
                matrizCamino[i][j] = 0;
            }
        }
        for (int i = 0; i < vertices.size(); i++) {
            for (int j = 0; j < vertices.size(); j++) {
                if (i == j) {
                    matrizCamino[i][j] = 0;
                } else {
                    if (matrizAdy[i][j] == 1) {
                        if (matrizCamino[i][j] == 0) {
                            do {
                                captura = JOptionPane.showInputDialog(
                                        String.format("El peso para %s --> %s", vertices.get(i).toString(),
                                                vertices.get(j).toString()));
                                if (captura == null) {
                                    captura = "-1";
                                }

                                distancia = Integer.parseInt(captura);
                            } while (distancia <= 0);

                            matrizCamino[i][j] = distancia;
                            if (!dirigido) {
                                matrizCamino[j][i] = distancia;
                            }

                        }
                    } else {
                        matrizCamino[i][j] = 10000;

                    }
                }
            }
        }
    }

    public ArrayList<Vertice> recorridoProfundidad() {
        ArrayList<Vertice> salida = new ArrayList<>();
        int i = 0;
        marcados.clear();
        Stack pilita = new Stack<>();

        while (vertices.size() != marcados.size()) {
            Vertice vertice = vertices.get(i);
            if (!marcado(vertice)) {
                marcados.add(vertice);
                pilita.push(vertice);
            }

            i++;
            while (!pilita.empty()) {
                Vertice procesado = (Vertice) pilita.pop();
                salida.add(procesado);

                int index = indice(procesado);
                ArrayList<Vertice> aux = adyacentes.get(index);

                for (Vertice x : aux) {
                    if (!marcado(x)) {
                        marcados.add(x);
                        pilita.push(x);
                    }
                }
            }
        }
        return salida;
    }

    public ArrayList<Vertice> recorridoAnchura() {
        ArrayList<Vertice> salida = new ArrayList<>();
        int i = 0;
        marcados.clear();
        Queue colita = new LinkedList<>();

        while (vertices.size() != marcados.size()) {
            Vertice vertice = vertices.get(i);
            if (!marcado(vertice)) {
                marcados.add(vertice);
                colita.offer(vertice);
            }

            i++;
            while (!colita.isEmpty()) {
                Vertice procesado = (Vertice) colita.poll();
                salida.add(procesado);

                int index = indice(procesado);
                ArrayList<Vertice> aux = adyacentes.get(index);

                for (Vertice x : aux) {
                    if (!marcado(x)) {
                        marcados.add(x);
                        colita.offer(x);
                    }
                }
            }
        }
        return salida;
    }

    private boolean marcado(Vertice v) {
        return marcados.contains(v);
    }

    private int indice(Vertice v) {
        return vertices.indexOf(v);
    }

    public ArrayList<Vertice> getVertices() {
        return vertices;
    }

    public void setVertices(ArrayList<Vertice> vertices) {
        this.vertices = vertices;
    }

    public ArrayList<ArrayList> getAdyacentes() {
        return adyacentes;
    }

    public void setAdyacentes(ArrayList<ArrayList> adyacentes) {
        this.adyacentes = adyacentes;
    }

    public ArrayList<Vertice> getMarcados() {
        return marcados;
    }

    public void setMarcados(ArrayList<Vertice> marcados) {
        this.marcados = marcados;
    }

    public int[][] getMatrizAdy() {
        return matrizAdy;
    }

    public void setMatrizAdy(int[][] matrizAdy) {
        this.matrizAdy = matrizAdy;
    }

    public int[][] getMatrizCamino() {
        return matrizCamino;
    }

    public void setMatrizCamino(int[][] matrizCamino) {
        this.matrizCamino = matrizCamino;
    }

    public <T extends Comparable> Vertice leerVertice(T dato) {
        for (Vertice x : vertices) {
            if (dato.compareTo(x.getV()) == 0) {
                return x;
            }
        }

        return null;
    }

    public int[][] floydWarshall() {
        int[][] dist = new int[vertices.size()][vertices.size()];
        for (int i = 0; i < vertices.size(); i++) {
            for (int j = 0; j < vertices.size(); j++) {
                dist[i][j] = matrizCamino[i][j];
            }
        }
        for (int k = 0; k < vertices.size(); k++) {
            for (int i = 0; i < vertices.size(); i++) {
                for (int j = 0; j < vertices.size(); j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }
        return dist;
    }

    public int[] dijkstra(Vertice origen) {
        int[] D = new int[vertices.size()];
        boolean[] S = new boolean[vertices.size()];
        int indexOrigen = indice(origen);
        for (int i = 0; i < vertices.size(); i++) {
            D[i] = matrizCamino[indexOrigen][i];
            S[i] = false;
        }
        S[indexOrigen] = true;
        D[indexOrigen] = 0;
        for (int i = 1; i < vertices.size(); i++) {
            int v = -1;
            int minimo = Integer.MAX_VALUE;
            for (int j = 0; j < vertices.size(); j++) {
                if (!S[j] && D[j] < minimo) {
                    minimo = D[j];
                    v = j;
                }
            }
            if (v == -1) {
                break;
            }
            S[v] = true;
            for (int w = 0; w < vertices.size(); w++) {
                if (!S[w] && matrizCamino[v][w] != 10000) {
                    if (D[v] + matrizCamino[v][w] < D[w]) {
                        D[w] = D[v] + matrizCamino[v][w];
                    }
                }
            }
        }
        return D;
    }

    public ArrayList<Vertice[]> prim() {
        int n = vertices.size();
        boolean[] enArbol = new boolean[vertices.size()];
        int[] costo = new int[vertices.size()];
        Vertice[] padre = new Vertice[vertices.size()];
        ArrayList<Vertice[]> arbolMinimo = new ArrayList();
        for (int i = 0; i < n; i++) {
            costo[i] = 10000;
            padre[i] = null;
        }
        costo[0] = 0;
        for (int i = 0; i < n; i++) {
            int u = -1;
            for (int j = 0; j < n; j++) {
                if (!enArbol[j] && (u == -1 || costo[j] < costo[u])) {
                    u = j;
                }
            }
            enArbol[u] = true;
            Vertice verticeU = vertices.get(u);
            if (padre[u] != null) {
                arbolMinimo.add(new Vertice[] { padre[u], verticeU });
            }
            ArrayList<Vertice> vecinos = adyacentes.get(u);
            for (Vertice w : vecinos) {
                int indexW = indice(w);
                if (!enArbol[indexW] && matrizCamino[u][indexW] < costo[indexW]) {
                    costo[indexW] = matrizCamino[u][indexW];
                    padre[indexW] = verticeU;
                }
            }
        }
        return arbolMinimo;
    }

    public ArrayList<Vertice[]> kruskal() {
        ArrayList<Vertice[]> arbolMinimo = new ArrayList();
        ArrayList<int[]> pesos = new ArrayList();
        ArrayList<Vertice[]> arcosVertices = new ArrayList();

        // Recopilar aristas válidas
        for (int i = 0; i < vertices.size(); i++) {
            ArrayList<Vertice> vecinos = adyacentes.get(i);
            for (Vertice des : vecinos) {
                int j = indice(des);
                int peso = matrizCamino[i][j];
                if (peso != 0 && peso != 10000) {
                    arcosVertices.add(new Vertice[] { vertices.get(i), des });
                    pesos.add(new int[] { peso });
                }
            }
        }

        // Ordenar aristas por peso (Bubble Sort)
        for (int i = 0; i < arcosVertices.size() - 1; i++) {
            for (int j = 0; j < arcosVertices.size() - i - 1; j++) {
                if (pesos.get(j)[0] > pesos.get(j + 1)[0]) {
                    int[] tempPeso = pesos.get(j);
                    pesos.set(j, pesos.get(j + 1));
                    pesos.set(j + 1, tempPeso);
                    Vertice[] tempArco = arcosVertices.get(j);
                    arcosVertices.set(j, arcosVertices.get(j + 1));
                    arcosVertices.set(j + 1, tempArco);
                }
            }
        }

        int[] padre = new int[vertices.size()];
        for (int i = 0; i < vertices.size(); i++) {
            padre[i] = i;
        }

        for (int i = 0; i < arcosVertices.size(); i++) {
            Vertice org = arcosVertices.get(i)[0];
            Vertice des = arcosVertices.get(i)[1];
            int raizOrg = encontrarRaiz(padre, indice(org));
            int raizDes = encontrarRaiz(padre, indice(des));
            if (raizOrg != raizDes) {
                arbolMinimo.add(new Vertice[] { org, des });
                padre[raizOrg] = raizDes;
            }
            if (arbolMinimo.size() == vertices.size() - 1) {
                break;
            }
        }

        return arbolMinimo;
    }

    private int encontrarRaiz(int[] padre, int i) {
        while (padre[i] != i) {
            i = padre[i];
        }
        return i;
    }

    public boolean isDirigido() {
        return dirigido;
    }

    public void setDirigido(boolean dirigido) {
        this.dirigido = dirigido;
    }

}
