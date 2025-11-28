package com.example.interfaces;
import com.example.modelo.Producto;

/**
 * Interfaz para cálculo de impuestos.
 * SOLID: I (Segregación de Interfaces) - Interface específica para cálculo de impuestos.
 * SOLID: D (Inversión de Dependencias) - Abstracción que permite inyectar dependencias.
 */
public interface CalculadoraImpuesto {
    double calcularImpuesto(Producto producto);
    String getCategoria();
}