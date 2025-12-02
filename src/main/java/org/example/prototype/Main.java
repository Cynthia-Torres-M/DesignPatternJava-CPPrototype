package org.example.prototype;

import org.example.util.Color;

public class Main {
    public static void main(String[] args) {
        // Prototipos base
        ZapatoDeportivo prototipoDeportivo = new ZapatoDeportivo("42", Color.AZUL, "Tela", true);
        ZapatoFormal prototipoFormal = new ZapatoFormal("40", Color.NEGRO, "Cuero", false);

        // Clonar a partir del prototipo Deportivo
        ZapatoDeportivo deportivoClonado = prototipoDeportivo.clone();
        deportivoClonado.clone();

        ZapatoDeportivo deportivoModificado = prototipoDeportivo.clone();
        deportivoModificado.color = Color.ROJO;

        // Clonar a partir del prototipo Formal
        ZapatoFormal formalClonado = prototipoFormal.clone();

        // Output
        System.out.println("==== Prototype Pattern – Zapatos ====");
        System.out.println("Zapato Deportivo Original: " + prototipoDeportivo);
        System.out.println("Zapato Deportivo Clonado: " + deportivoClonado);
        System.out.println("Zapato Deportivo Modificado: " + deportivoModificado);
        System.out.println("--------------------------------------");
        System.out.println("Zapato Formal Original: " + prototipoFormal);
        System.out.println("Zapato Formal Clonado: " + formalClonado);


    }
}