package com.example.servicios;

import com.example.interfaces.CalculadoraImpuesto;
import com.example.modelo.Producto;

/**
 * Calculadora de impuestos para ropa.
 * SOLID: S (Responsabilidad Única) - Solo calcula impuestos de ropa.
 * SOLID: O (Abierto/Cerrado) - Implementación concreta que no requiere modificación al agregar nuevas categorías.
 * SOLID: D (Inversión de Dependencias) - Implementa la abstracción CalculadoraImpuesto.
 */
public class ImpuestoRopa implements CalculadoraImpuesto {
    private static final double TASA_IMPUESTO = 0.10; // 10%

    @Override
    public double calcularImpuesto(Producto producto) {
        return producto.getPrecio() * TASA_IMPUESTO;
    }

    @Override
    public String getCategoria() {
        return "ROPA";
    }
}