package modelo;

public class Producto implements Comparable<Producto> {
    private String codigo;
    private String nombre;
    private String clasificacion;

    public Producto() {
    }

    public Producto(String codigo, String nombre, String clasificacion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.clasificacion = clasificacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    @Override
    public String toString() {
        return "Producto{" + "codigo=" + codigo + ", nombre=" + nombre + ", clasificacion=" + clasificacion + '}';
    }

    @Override
    public int compareTo(Producto o) {
        return this.clasificacion.compareTo(o.clasificacion);
    }
}
