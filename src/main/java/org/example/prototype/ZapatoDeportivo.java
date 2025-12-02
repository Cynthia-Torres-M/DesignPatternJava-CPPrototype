package org.example.prototype;

import org.example.util.Color;

public class ZapatoDeportivo extends Zapato {

    private boolean tieneAire;

    public ZapatoDeportivo(String talla, Color color, String material, boolean tieneAire) {
        super(talla, color, material);
        this.tieneAire = tieneAire;
    }

    @Override
    public ZapatoDeportivo clone() {
        return (ZapatoDeportivo) super.clone();
    }

    @Override
    public String toString() {
        return "ZapatoDeportivo{" +
                "talla='" + talla + '\'' +
                ", color=" + color +
                ", material='" + material + '\'' +
                ", tieneAire=" + tieneAire +
                '}';
    }
}
