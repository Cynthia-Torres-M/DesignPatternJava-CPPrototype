package org.example.prototype;

import org.example.util.Color;

public class ZapatoFormal extends Zapato {

    private boolean puntaCuadrada;

    public ZapatoFormal(String talla, Color color, String material, boolean puntaCuadrada) {
        super(talla, color, material);
        this.puntaCuadrada = puntaCuadrada;
    }

    @Override
    public ZapatoFormal clone() {
        return (ZapatoFormal) super.clone();
    }

    @Override
    public String toString() {
        return "ZapatoFormal{" +
                "talla='" + talla + '\'' +
                ", color=" + color +
                ", material='" + material + '\'' +
                ", puntaCuadrada=" + puntaCuadrada +
                '}';
    }
}
