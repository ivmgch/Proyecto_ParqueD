package org.example.Model;

public class Visitantes {
    private int IDVisitante;
    private String Nombre;
    private int Edad;
    private String Direccion;

    public Visitantes(int IDVisitante, String nombre, int edad, String direccion) {
        this.IDVisitante = IDVisitante;
        Nombre = nombre;
        Edad = edad;
        Direccion = direccion;
    }

    public int getIDVisitante() {
        return IDVisitante;
    }

    public void setIDVisitante(int IDVisitante) {
        this.IDVisitante = IDVisitante;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public int getEdad() {
        return Edad;
    }

    public void setEdad(int edad) {
        Edad = edad;
    }

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String direccion) {
        Direccion = direccion;
    }

    @Override
    public String toString() {
        return "Visitantes{" +
                "IDVisitante=" + IDVisitante +
                ", Nombre='" + Nombre + '\'' +
                ", Edad=" + Edad +
                ", Direccion='" + Direccion + '\'' +
                '}';
    }
}
