package org.example.Model;

import java.time.LocalDate;
import java.time.LocalTime;

public class UsoAtracciones {
    private int IDUso;
    private int IDEntrada;
    private int IDAtraccion;
    private LocalDate Fecha;
    private LocalTime Hora;

    public UsoAtracciones(int IDUso, int IDEntrada, int IDAtraccion, LocalDate fecha, LocalTime hora) {
        this.IDUso = IDUso;
        this.IDEntrada = IDEntrada;
        this.IDAtraccion = IDAtraccion;
        Fecha = fecha;
        Hora = hora;
    }

    public int getIDUso() {
        return IDUso;
    }

    public void setIDUso(int IDUso) {
        this.IDUso = IDUso;
    }

    public int getIDEntrada() {
        return IDEntrada;
    }

    public void setIDEntrada(int IDEntrada) {
        this.IDEntrada = IDEntrada;
    }

    public int getIDAtraccion() {
        return IDAtraccion;
    }

    public void setIDAtraccion(int IDAtraccion) {
        this.IDAtraccion = IDAtraccion;
    }

    public LocalDate getFecha() {
        return Fecha;
    }

    public void setFecha(LocalDate fecha) {
        Fecha = fecha;
    }

    public LocalTime getHora() {
        return Hora;
    }

    public void setHora(LocalTime hora) {
        Hora = hora;
    }

    @Override
    public String toString() {
        return "UsoAtracciones{" +
                "IDUso=" + IDUso +
                ", IDEntrada=" + IDEntrada +
                ", IDAtraccion=" + IDAtraccion +
                ", Fecha=" + Fecha +
                ", Hora=" + Hora +
                '}';
    }
}
