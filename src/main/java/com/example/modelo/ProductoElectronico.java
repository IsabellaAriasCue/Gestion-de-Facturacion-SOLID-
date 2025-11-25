package com.example.modelo;

/**
 * Producto específico para electrónicos.
 * SOLID: S (Responsabilidad Única) - Solo representa un producto de tipo electrónico.
 * SOLID: L (Liskov) - Puede sustituir a Producto sin romper funcionalidad.
 */
public class ProductoElectronico extends Producto {
    public ProductoElectronico(String nombre, double precio) {
        super(nombre, precio, "ELECTRONICO");
    }
}