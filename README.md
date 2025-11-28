# 🧾 Sistema de Gestión de Facturación  
Proyecto desarrollado en Java aplicando principios SOLID, buenas prácticas, patrones de diseño y una estructura modular clara.  
Este sistema permite registrar productos, calcular impuestos específicos y generar una factura final.

---

## 📌 Descripción General  
El sistema gestiona distintos tipos de productos (alimentos, ropa, electrónicos), cada uno con reglas particulares de impuestos.  
El objetivo es aplicar una arquitectura limpia, modular y extensible para facilitar el mantenimiento y futuras mejoras.

---

## 📁 Estructura del Proyecto  

```

src/main/java/com/example
│
├── aplicacion/           # Punto de entrada de la aplicación (Main)
│
├── interfaces/           # Contratos y abstracciones (Factory, Calculadora)
│
├── modelo/               # Entidades del sistema (Producto, Factura, etc.)
│   ├── ProductoAlimento
│   ├── ProductoElectronico
│   ├── ProductoRopa
│
├── servicios/            # Servicios para cálculo de impuestos por tipo
│
└── util/                 # Utilidades como Consola y Logger

````

---

## 🧱 Arquitectura Aplicada  
El proyecto sigue una estructura por capas, permitiendo claridad y separación de responsabilidades:

- **Capa de Modelo** → define las entidades principales.  
- **Capa de Servicios** → contiene la lógica de cálculo de impuestos.  
- **Capa de Interfaces** → expone contratos y abstrae las implementaciones.  
- **Capa de Aplicación** → contiene el flujo de ejecución y entrada del usuario.  
- **Capa Utilitaria** → herramientas comunes como impresiones y manejo de logs.

---

## 🎯 Principios SOLID Utilizados  

- **S — Responsabilidad Única:** cada clase tiene un propósito claro.  
- **O — Abierto/Cerrado:** se pueden agregar nuevos productos sin modificar los existentes.  
- **L — Sustitución de Liskov:** las subclases funcionan como el tipo base Producto.  
- **I — Segregación de Interfaces:** solo se crean interfaces necesarias.  
- **D — Inversión de Dependencias:** el sistema depende de abstracciones, no de implementaciones.

---

## 🧩 Patrones de Diseño Implementados  

- **Factory Method / Abstract Factory:** creación flexible de productos por categoría.  
- **Strategy:** cálculo de impuestos según el tipo de producto.  
- **(Opcional) Template Method:** comportamiento común en productos (según tu implementación).

---

## 🚀 Cómo Ejecutar el Proyecto  

1. Tener instalado **Java 17 o superior**.  
2. Clonar el repositorio:  

```bash
git clone https://github.com/usuario/gestion-facturacion.git
````

3. Acceder al proyecto:

```bash
cd gestion-facturacion
```

4. Compilar con Maven:

```bash
mvn clean install
```

5. Ejecutar el JAR generado:

```bash
java -jar target/gestion-facturacion.jar
```

O ejecutarlo directamente desde tu IDE (IntelliJ IDEA recomendado).

---

## 📦 Tecnologías Usadas

* ☕ **Java**
* 📦 **Maven**
* 💻 **IntelliJ IDEA**
* 🔍 **SonarLint / SonarQube**
* 🧱 **POO (Programación Orientada a Objetos)**
* 🧩 **Patrones de diseño**


---

## ✍️ Autor
**Isabella Arias**, Proyecto realizado con fines académicos, aplicando buenas prácticas de desarrollo y arquitectura limpia.

---
