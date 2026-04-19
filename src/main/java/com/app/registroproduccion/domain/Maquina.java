package com.app.registroproduccion.domain;

public enum Maquina {
    MAQUINA_1("Máquina 1", 12),
    MAQUINA_2("Máquina 2", 16);

    private final String nombreMostrar;
    private final int numeroBoquillas;

    Maquina(String nombreMostrar, int numeroBoquillas) {
        this.nombreMostrar = nombreMostrar;
        this.numeroBoquillas = numeroBoquillas;
    }

    public String getNombreMostrar() {
        return nombreMostrar;
    }

    public int getNumeroBoquillas() {
        return numeroBoquillas;
    }

    public static Maquina fromParam(String value) {
        if (value == null) return null;
        String v = value.trim();
        if (v.equalsIgnoreCase("MAQUINA_1") || v.equalsIgnoreCase("M1") || v.equalsIgnoreCase("Máquina 1") || v.equalsIgnoreCase("Maquina 1")) {
            return MAQUINA_1;
        }
        if (v.equalsIgnoreCase("MAQUINA_2") || v.equalsIgnoreCase("M2") || v.equalsIgnoreCase("Máquina 2") || v.equalsIgnoreCase("Maquina 2")) {
            return MAQUINA_2;
        }
        return null;
    }
}

