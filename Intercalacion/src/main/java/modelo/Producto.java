/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author cdavi
 */
public class Producto implements Comparable<Producto> {

    private int codigo;
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto() {
    }

    public Producto(int codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // ? como te dije esto tendria que ir aqui
    public static Producto objProducto(String linea) {
        String[] datos = linea.split(",");
        return new Producto(
                Integer.parseInt(datos[0]),
                datos[1], Double.parseDouble(datos[2]),
                Integer.parseInt(datos[3]));

    }

    @Override
    public int compareTo(Producto o) {
        return Integer.compare(this.codigo, o.codigo);
    }

    // ? tenes que tener el toString para que se escriban correctamente
    @Override
    public String toString() {
        return codigo + "," + nombre + "," + precio + "," + cantidad;
    }

}
