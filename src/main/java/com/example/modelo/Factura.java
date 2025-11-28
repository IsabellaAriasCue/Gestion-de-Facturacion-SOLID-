package com.example.modelo;

import com.example.interfaces.CalculadoraImpuesto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Clase Factura que gestiona productos y cálculos.
 * SOLID: S (Responsabilidad Única) - Solo gestiona la lista de productos y cálculos totales.
 * SOLID: D (Inversión de Dependencias) - Depende de abstracciones (CalculadoraImpuesto) no de implementaciones concretas.
 */
public class Factura {
    private static final Logger LOGGER = Logger.getLogger(Factura.class.getName());
    private static final String SEPARADOR = "========================================";
    private static final String LINEA = "----------------------------------------";
    private static final String TITULO = "📄           FACTURA DETALLADA            📄";

    private final List<Producto> productos;
    private final Map<String, CalculadoraImpuesto> calculadoras;

    public Factura(List<CalculadoraImpuesto> calculadoras) {
        this.productos = new ArrayList<>();
        this.calculadoras = new HashMap<>();
        for (CalculadoraImpuesto calculadora : calculadoras) {
            this.calculadoras.put(calculadora.getCategoria(), calculadora);
        }
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public double calcularSubtotal() {
        return productos.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
    }

    public double calcularImpuestos() {
        return productos.stream()
                .mapToDouble(this::calcularImpuestoProducto)
                .sum();
    }

    private double calcularImpuestoProducto(Producto producto) {
        CalculadoraImpuesto calculadora = calculadoras.get(producto.getCategoria());
        if (calculadora == null) {
            return 0.0;
        }
        return calculadora.calcularImpuesto(producto);
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularImpuestos();
    }

    public void mostrarFactura() {
        LOGGER.log(Level.INFO, SEPARADOR);
        LOGGER.log(Level.INFO, TITULO);
        LOGGER.log(Level.INFO, SEPARADOR);
        LOGGER.log(Level.INFO, "");

        for (Producto producto : productos) {
            double impuesto = calcularImpuestoProducto(producto);
            String emojiCategoria = obtenerEmojiCategoria(producto.getCategoria());
            LOGGER.log(Level.INFO, "{0} Producto: {1}", new Object[]{emojiCategoria, producto.getNombre()});
            LOGGER.log(Level.INFO, "📦 Categoría: {0}", producto.getCategoria());
            LOGGER.log(Level.INFO, "💰 Precio: ${0,number,#0.00}", producto.getPrecio());
            LOGGER.log(Level.INFO, "💸 Impuesto: ${0,number,#0.00}", impuesto);
            LOGGER.log(Level.INFO, LINEA);
        }

        LOGGER.log(Level.INFO, "");
        LOGGER.log(Level.INFO, "🧾 SUBTOTAL: ${0,number,#0.00}", calcularSubtotal());
        LOGGER.log(Level.INFO, "📊 IMPUESTOS TOTALES: ${0,number,#0.00}", calcularImpuestos());
        LOGGER.log(Level.INFO, "✅ TOTAL A PAGAR: ${0,number,#0.00}", calcularTotal());
        LOGGER.log(Level.INFO, SEPARADOR);
    }

    private String obtenerEmojiCategoria(String categoria) {
        switch (categoria) {
            case "ALIMENTO":
                return "🍎";
            case "ROPA":
                return "👕";
            case "ELECTRONICO":
                return "💻";
            default:
                return "📦";
        }
    }

    public List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }
}