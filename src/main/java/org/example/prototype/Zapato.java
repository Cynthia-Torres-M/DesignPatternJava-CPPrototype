package org.example.prototype;

import org.example.util.Color;

public abstract class Zapato implements Cloneable {

    protected String talla;
    protected Color color;
    protected String material;

    public Zapato(String talla, Color color, String material) {
        this.talla = talla;
        this.color = color;
        this.material = material;
    }

    // Método de clonación (Prototype)
    @Override
    public Zapato clone() {
        try {
            return (Zapato) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Error al clonar zapato", e);
        }
    }

    @Override
    public String toString() {
        return "Zapato{" +
                "talla='" + talla + '\'' +
                ", color=" + color +
                ", material='" + material + '\'' +
                '}';
    }
}
