/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author cdavi
 */
public class Empleado implements Comparable<Empleado> {
    private String nombre;
    private double salario;
    private LocalDate fechaIngreso;

    public Empleado() {
    }

    public Empleado(String nombre, double salario, LocalDate fechaIngreso) {
        this.nombre = nombre;
        this.salario = salario;
        this.fechaIngreso = fechaIngreso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public int diasTrabajo() {
        if (fechaIngreso == null) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser null");
        }

        return (int) ChronoUnit.DAYS.between(fechaIngreso, LocalDate.now());
    }

    @Override
    public int compareTo(Empleado o) {
        Empleado actual = this;
        return Double.compare(actual.getSalario(), o.getSalario());
    }

}
