package com.example.modelo;

/**
 * Clase base Producto.
 * SOLID: S (Responsabilidad Única) - Solo representa datos de un producto.
 * SOLID: L (Liskov) - Clase base para productos específicos que pueden sustituirla.
 */
public abstract class Producto {
    private final String nombre;
    private final double precio;
    private final String categoria;

    protected Producto(String nombre, double precio, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCategoria() {
        return categoria;
    }
}