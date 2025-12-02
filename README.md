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

prototype-zapatos/
├── pom.xml
└── src
└── main
└── java
└── com
└── example
├── Main.java
├── prototype
│ ├── Zapato.java
│ ├── ZapatoDeportivo.java
│ └── ZapatoFormal.java
└── util
└── Color.java

