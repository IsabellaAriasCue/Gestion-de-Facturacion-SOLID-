package com.example.modelo;

/**
 * Producto específico para alimentos.
 * SOLID: S (Responsabilidad Única) - Solo representa un producto de tipo alimento.
 * SOLID: L (Liskov) - Puede sustituir a Producto sin romper funcionalidad.
 */
public class ProductoAlimento extends Producto {
    public ProductoAlimento(String nombre, double precio) {
        super(nombre, precio, "ALIMENTO");
    }
}