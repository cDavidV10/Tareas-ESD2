/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author cdavi
 */
public class Vertice<T> implements Comparable<Vertice> {

    T v;
    int x;
    int y;

    public Vertice(T v, int x, int y) {
        this.v = v;
        this.x = x;
        this.y = y;
    }

    public void setV(T v) {
        this.v = v;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public T getV() {
        return v;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public String toString() {
        return "" + v;
    }

    @Override
    public int compareTo(Vertice o) {
        if (this.getV().equals(o.getV())) {
            return 0;
        }

        return -1;
    }

}
