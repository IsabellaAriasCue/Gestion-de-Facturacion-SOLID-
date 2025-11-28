package com.example.servicios;

import com.example.interfaces.CalculadoraImpuesto;
import com.example.modelo.Producto;

/**
 * Calculadora de impuestos para alimentos.
 * SOLID: S (Responsabilidad Única) - Solo calcula impuestos de alimentos.
 * SOLID: O (Abierto/Cerrado) - Implementación concreta que no requiere modificación al agregar nuevas categorías.
 * SOLID: D (Inversión de Dependencias) - Implementa la abstracción CalculadoraImpuesto.
 */
public class ImpuestoAlimentos implements CalculadoraImpuesto {
    private static final double TASA_IMPUESTO = 0.05; // 5%

    @Override
    public double calcularImpuesto(Producto producto) {
        return producto.getPrecio() * TASA_IMPUESTO;
    }

    @Override
    public String getCategoria() {
        return "ALIMENTO";
    }
}