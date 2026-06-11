/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbol;

import java.util.ArrayList;

/**
 *
 * @author cdavi
 */
public class ArbolBinario<T> {

    private Nodo raiz;

    public ArbolBinario() {
        this.raiz = null;
    }

    public boolean isEmpty() {
        return raiz == null;
    }

    public Nodo getRaiz() {
        return raiz;
    }

    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }

    protected ArrayList<T> preOrdenNID(Nodo raiz, ArrayList a) {
        if (raiz != null) {
            a.add(raiz.getDato());
            preOrdenNID(raiz.getEnlaceIzquierdo(), a);
            preOrdenNID(raiz.getEnlaceDerecha(), a);
        }
        return a;
    }

    protected ArrayList<T> inOrdenIND(Nodo raiz, ArrayList a) {
        if (raiz != null) {
            inOrdenIND(raiz.getEnlaceIzquierdo(), a);
            a.add(raiz.getDato());
            inOrdenIND(raiz.getEnlaceDerecha(), a);
        }
        return a;
    }

    protected ArrayList<T> postOrdenIDN(Nodo raiz, ArrayList a) {
        if (raiz != null) {
            postOrdenIDN(raiz.getEnlaceIzquierdo(), a);
            postOrdenIDN(raiz.getEnlaceDerecha(), a);
            a.add(raiz.getDato());
        }
        return a;
    }

    public <T extends Comparable> Nodo buscar(T dato) {
        return buscar(dato, raiz);
    }

    private <T extends Comparable> Nodo buscar(T dato, Nodo raiz) {
        if (raiz == null) {
            return null;
        }

        if (dato.compareTo(raiz.getDato()) < 0) {
            return buscar(dato, raiz.getEnlaceIzquierdo());
        }

        if (dato.compareTo(raiz.getDato()) > 0) {
            return buscar(dato, raiz.getEnlaceDerecha());
        }

        return raiz;
    }

    // ? Metodos de los arboles

    // * 1
    protected int peso(Nodo raiz) {
        if (raiz == null)
            return 0;
        return 1 + peso(raiz.getEnlaceIzquierdo()) + peso(raiz.getEnlaceDerecha());
    }

    // * 2
    protected ArrayList<T> padreDosHijos(Nodo raiz, ArrayList dato) {
        if (raiz == null) {

            return null;
        }

        if (raiz.getEnlaceIzquierdo() != null && raiz.getEnlaceDerecha() != null) {
            dato.add(raiz.getDato());
            padreDosHijos(raiz.getEnlaceIzquierdo(), dato);
            padreDosHijos(raiz.getEnlaceDerecha(), dato);
        }

        return dato;

    }

    // * 3
    protected int mayor(Nodo raiz) {
        if (raiz.getEnlaceDerecha() == null) {
            return Integer.parseInt(raiz.getDato().toString());
        }

        return mayor(raiz.getEnlaceDerecha());
    }

    // * 4
    protected int menor(Nodo raiz) {
        if (raiz.getEnlaceIzquierdo() == null) {
            return Integer.parseInt(raiz.getDato().toString());
        }

        return mayor(raiz.getEnlaceIzquierdo());
    }

    // * 5
    protected int obtenerSumaDerecha(Nodo raiz) {
        if (raiz == null) {
            return 0; // Si esta vacio
        }
        int suma = (int) raiz.getDato() + obtenerSumaDerecha(raiz.getEnlaceDerecha())
                + obtenerSumaDerecha(raiz.getEnlaceIzquierdo());
        return suma;

    }

    // * 6
    protected int cantidadImpares(Nodo raiz) {
        int total = 0;

        if (raiz == null) {
            return 0;
        }

        if ((int) raiz.getDato() % 2 != 0) {
            total++;
        }

        cantidadImpares(raiz.getEnlaceDerecha());
        cantidadImpares(raiz.getEnlaceIzquierdo());

        return total;
    }

    // * 7
    protected int altura(Nodo raiz) {
        if (raiz == null) {
            return 0;
        }

        if (isHoja(raiz)) {
            return 1;
        } else {
            int ra = (raiz.getEnlaceIzquierdo() == null) ? 0 : altura(raiz.getEnlaceIzquierdo());
            int rb = (raiz.getEnlaceDerecha() == null) ? 0 : altura(raiz.getEnlaceDerecha());

            return Math.max(ra, rb) + 1;
        }

    }

    // * 12
    protected int calcularLongitud() {
        return altura(raiz) - 1;
    }

    // * 13
    protected ArrayList<T> obtenerRamaMasLarga(Nodo raiz, ArrayList rl) {
        if (raiz == null) {
            return rl;
        }
        rl.add(raiz.getDato());
        int alturaRamaDerecha = altura(raiz.getEnlaceDerecha());
        int alturaRamaIzquierda = altura(raiz.getEnlaceIzquierdo());

        if (alturaRamaDerecha >= alturaRamaIzquierda) {
            obtenerRamaMasLarga(raiz.getEnlaceDerecha(), rl);
        } else {
            obtenerRamaMasLarga(raiz.getEnlaceIzquierdo(), rl);
        }
        return rl;
    }

    protected ArrayList<T> verHojas(Nodo raiz, ArrayList dato) {
        if (raiz == null) {
            return null;
        }

        if (raiz.getEnlaceIzquierdo() == null && raiz.getEnlaceDerecha() == null) {
            dato.add(raiz.getDato());
        } else {
            verHojas(raiz.getEnlaceIzquierdo(), dato);
            verHojas(raiz.getEnlaceDerecha(), dato);
        }

        return dato;
    }

    protected ArrayList<T> padres(Nodo raiz, ArrayList dato) {

        if (raiz == null) {
            return null;
        }

        if (raiz.getEnlaceIzquierdo() != null || raiz.getEnlaceDerecha() != null) {
            dato.add(raiz.getDato());
            padres(raiz.getEnlaceIzquierdo(), dato);
            padres(raiz.getEnlaceDerecha(), dato);
        }

        return dato;
    }

    protected int sumatoriaHojas(Nodo raiz, int dato) {
        if (raiz == null) {
            return dato;
        }

        if (raiz.getEnlaceDerecha() == null && raiz.getEnlaceIzquierdo() == null) {
            return dato + Integer.parseInt(raiz.getDato().toString());
        } else {
            int sum = dato;
            sum = sumatoriaHojas(raiz.getEnlaceIzquierdo(), sum);
            sum = sumatoriaHojas(raiz.getEnlaceDerecha(), sum);
            return sum;
        }
    }

    private boolean isHoja(Nodo raiz) {
        return (raiz.getEnlaceIzquierdo() == null)
                && (raiz.getEnlaceDerecha() == null);
    }

    public void limpiar() {
        this.raiz = null;
    }
}
