package org.example.Model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Entradas {
    private int IDEntrada;
    private int IDVisitante;
    private LocalDate fecha;
    private LocalTime Hora;
    private double precio;

    public Entradas(int IDEntrada, int IDVisitante, LocalDate fecha, LocalTime hora, double precio) {
        this.IDEntrada = IDEntrada;
        this.IDVisitante = IDVisitante;
        this.fecha = fecha;
        Hora = hora;
        this.precio = precio;
    }

    public int getIDEntrada() {
        return IDEntrada;
    }

    public void setIDEntrada(int IDEntrada) {
        this.IDEntrada = IDEntrada;
    }

    public int getIDVisitante() {
        return IDVisitante;
    }

    public void setIDVisitante(int IDVisitante) {
        this.IDVisitante = IDVisitante;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return Hora;
    }

    public void setHora(LocalTime hora) {
        Hora = hora;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Entradas{" +
                "IDEntrada=" + IDEntrada +
                ", IDVisitante=" + IDVisitante +
                ", fecha=" + fecha +
                ", Hora=" + Hora +
                ", precio=" + precio +
                '}';
    }
}
