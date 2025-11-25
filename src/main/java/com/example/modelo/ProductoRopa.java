package com.example.modelo;

/**
 * Producto específico para ropa.
 * SOLID: S (Responsabilidad Única) - Solo representa un producto de tipo ropa.
 * SOLID: L (Liskov) - Puede sustituir a Producto sin romper funcionalidad.
 */
public class ProductoRopa extends Producto {
    public ProductoRopa(String nombre, double precio) {
        super(nombre, precio, "ROPA");
    }
}