// src/main/java/com/example/aplicacion/Main.java
package com.example.aplicacion;

import com.example.interfaces.CalculadoraImpuesto;
import com.example.modelo.Factura;
import com.example.modelo.Producto;
import com.example.modelo.ProductoAlimento;
import com.example.modelo.ProductoElectronico;
import com.example.modelo.ProductoRopa;
import com.example.servicios.ImpuestoAlimentos;
import com.example.servicios.ImpuestoElectronicos;
import com.example.servicios.ImpuestoRopa;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Clase principal de la aplicación.
 * SOLID: D (Inversión de Dependencias) - Inyecta las dependencias (calculadoras) en Factura.
 * SOLID: O (Abierto/Cerrado) - Para agregar nuevas categorías solo se crea una nueva clase
 *        que implemente CalculadoraImpuesto y se agrega a la lista, sin modificar código existente.
 */
public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    private static final String MSG_INGRESE_PRECIO = "💵 Ingrese el precio:";
    private static final String MSG_PRODUCTO_AGREGADO = "✅ Producto agregado exitosamente.";
    private static final String MSG_OPCION_INVALIDA = "❌ Opción inválida. Intente nuevamente.";
    private static final String MSG_PRECIO_INVALIDO = "⚠️ Precio inválido. Intente nuevamente:";
    private static final String MSG_PRECIO_MAYOR_CERO = "⚠️ El precio debe ser mayor a cero. Intente nuevamente:";

    private Main() {
        throw new IllegalStateException("Clase de utilidad");
    }

    public static void main(String[] args) {
        List<CalculadoraImpuesto> calculadoras = new ArrayList<>();
        calculadoras.add(new ImpuestoAlimentos());
        calculadoras.add(new ImpuestoRopa());
        calculadoras.add(new ImpuestoElectronicos());

        Factura factura = new Factura(calculadoras);

        try (Scanner scanner = new Scanner(System.in)) {
            gestionarProductos(scanner, factura);
        }

        factura.mostrarFactura();
    }

    private static void gestionarProductos(Scanner scanner, Factura factura) {
        LOGGER.log(Level.INFO, "🏪 === SISTEMA DE FACTURACIÓN === 🏪\n");

        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    agregarProductoAlimento(scanner, factura);
                    break;
                case "2":
                    agregarProductoRopa(scanner, factura);
                    break;
                case "3":
                    agregarProductoElectronico(scanner, factura);
                    break;
                case "4":
                    continuar = false;
                    break;
                default:
                    LOGGER.log(Level.WARNING, MSG_OPCION_INVALIDA);
                    break;
            }
        }
    }

    private static void mostrarMenu() {
        LOGGER.log(Level.INFO, "\n📋 Seleccione una opción:");
        LOGGER.log(Level.INFO, "🍎 1. Agregar producto alimenticio");
        LOGGER.log(Level.INFO, "👕 2. Agregar producto de ropa");
        LOGGER.log(Level.INFO, "💻 3. Agregar producto electrónico");
        LOGGER.log(Level.INFO, "📄 4. Generar factura");
        LOGGER.log(Level.INFO, "👉 Opción: ");
    }

    private static void agregarProductoAlimento(Scanner scanner, Factura factura) {
        LOGGER.log(Level.INFO, "🍎 Ingrese el nombre del alimento:");
        String nombre = scanner.nextLine();
        LOGGER.log(Level.INFO, MSG_INGRESE_PRECIO);
        double precio = leerPrecio(scanner);

        Producto producto = new ProductoAlimento(nombre, precio);
        factura.agregarProducto(producto);
        LOGGER.log(Level.INFO, MSG_PRODUCTO_AGREGADO);
    }

    private static void agregarProductoRopa(Scanner scanner, Factura factura) {
        LOGGER.log(Level.INFO, "👕 Ingrese el nombre de la prenda:");
        String nombre = scanner.nextLine();
        LOGGER.log(Level.INFO, MSG_INGRESE_PRECIO);
        double precio = leerPrecio(scanner);

        Producto producto = new ProductoRopa(nombre, precio);
        factura.agregarProducto(producto);
        LOGGER.log(Level.INFO, MSG_PRODUCTO_AGREGADO);
    }

    private static void agregarProductoElectronico(Scanner scanner, Factura factura) {
        LOGGER.log(Level.INFO, "💻 Ingrese el nombre del producto electrónico:");
        String nombre = scanner.nextLine();
        LOGGER.log(Level.INFO, MSG_INGRESE_PRECIO);
        double precio = leerPrecio(scanner);

        Producto producto = new ProductoElectronico(nombre, precio);
        factura.agregarProducto(producto);
        LOGGER.log(Level.INFO, MSG_PRODUCTO_AGREGADO);
    }

    private static double leerPrecio(Scanner scanner) {
        while (true) {
            try {
                String precioStr = scanner.nextLine();
                double precio = Double.parseDouble(precioStr);
                if (precio > 0) {
                    return precio;
                }
                LOGGER.log(Level.WARNING, MSG_PRECIO_MAYOR_CERO);
            } catch (NumberFormatException e) {
                LOGGER.log(Level.WARNING, MSG_PRECIO_INVALIDO);
            }
        }
    }
}