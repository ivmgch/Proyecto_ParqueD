package org.example.Model;

public class Atracciones {
    private int IDAtraccion;
    private String Nombre;
    private String Descripcion;
    private double AlturaMinima;
    private double Precio;

    public Atracciones(int IDAtraccion, String nombre, String descripcion, double alturaMinima, double precio) {
        this.IDAtraccion = IDAtraccion;
        Nombre = nombre;
        Descripcion = descripcion;
        AlturaMinima = alturaMinima;
        Precio = precio;
    }

    public int getIDAtraccion() {
        return IDAtraccion;
    }

    public void setIDAtraccion(int IDAtraccion) {
        this.IDAtraccion = IDAtraccion;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public double getAlturaMinima() {
        return AlturaMinima;
    }

    public void setAlturaMinima(double alturaMinima) {
        AlturaMinima = alturaMinima;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double precio) {
        Precio = precio;
    }

    @Override
    public String toString() {
        return "Atracciones{" +
                "IDAtraccion=" + IDAtraccion +
                ", Nombre='" + Nombre + '\'' +
                ", Descripcion='" + Descripcion + '\'' +
                ", AlturaMinima=" + AlturaMinima +
                ", Precio=" + Precio +
                '}';
    }
}
