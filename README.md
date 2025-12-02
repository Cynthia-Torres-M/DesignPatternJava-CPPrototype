# Patrón Prototype – Ejemplo en Java (Zapatos)

Este proyecto demuestra el uso del **Patrón de Diseño Prototype**, aplicado al ejemplo de distintos tipos de **Zapatos** (deportivos y formales).  
El patrón Prototype permite **clonar objetos existentes** para crear nuevas instancias sin necesidad de repetir la construcción desde cero.

---

## 🎯 Objetivo del Patrón Prototype

El Patrón Prototype permite:

- Crear objetos mediante clonación.
- Evitar constructores complejos o costosos.
- Reducir la duplicación de código.
- Generar múltiples variantes de un objeto base de forma eficiente.

En este proyecto, clonamos **zapatos deportivos** y **zapatos formales**, cada uno con atributos propios.

---

## 📁 Estructura del Proyecto

```

prototype-zapatos/
├── pom.xml
└── src
└── main
└── java
└── com
└── example
├── Main.java
├── prototype
│   ├── Zapato.java
│   ├── ZapatoDeportivo.java
│   └── ZapatoFormal.java
└── util
└── Color.java

```

---

## 🧱 Implementación del Patrón Prototype

### Clase base: `Zapato` (Prototype)

- Implementa `Cloneable`
- Define el método `clone()`
- Contiene atributos generales
- **Usa atributos privados y setters públicos (Opción 2 aplicada)**

### ✔️ Opción 2 — Atributos privados + Setters públicos

Esta solución permite modificar los objetos clonados sin exponer directamente los atributos, evitando el error:

```

color has protected access

````

Setters agregados:

```java
public void setColor(Color color) {
    this.color = color;
}

public void setTalla(String talla) {
    this.talla = talla;
}

public void setMaterial(String material) {
    this.material = material;
}
````

---

## 🧪 Ejemplo de Uso

```java
ZapatoDeportivo prototipoDeportivo = new ZapatoDeportivo("42", Color.AZUL, "Tela", true);
ZapatoFormal prototipoFormal = new ZapatoFormal("40", Color.NEGRO, "Cuero", false);

// Clonación directa
ZapatoDeportivo deportivoClonado = prototipoDeportivo.clone();

// Clonación con modificación usando setters
ZapatoDeportivo deportivoModificado = prototipoDeportivo.clone();
deportivoModificado.setColor(Color.ROJO);

// Clonación formal
ZapatoFormal formalClonado = prototipoFormal.clone();
```

---

## ▶️ Cómo Ejecutar

### Compilar:

```
mvn clean install
```

### Ejecutar:

```
mvn exec:java
```

---

## ✅ Beneficios del Patrón Prototype

* Evita construir objetos desde cero.
* Reduce código duplicado.
* Permite crear múltiples variaciones fácilmente.
* Facilita el uso de “plantillas” de objetos.

---

## 🚀 Posibles Mejoras

* Agregar un **PrototypeRegistry**.
* Incluir más tipos de zapatos.
* Cargar prototipos desde JSON.
* Crear un menú de consola interactivo.

