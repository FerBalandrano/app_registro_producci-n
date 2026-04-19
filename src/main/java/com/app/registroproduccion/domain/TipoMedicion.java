package com.app.registroproduccion.domain;

public enum TipoMedicion {
    MEDICION_1(1, "Medición 1"),
    MEDICION_2(2, "Medición 2"),
    MEDICION_3(3, "Medición 3"),
    MEDICION_4(4, "Medición 4");

    private final int id;
    private final String nombreMostrar;

    TipoMedicion(int id, String nombreMostrar) {
        this.id = id;
        this.nombreMostrar = nombreMostrar;
    }

    public int getId() {
        return id;
    }

    public String getNombreMostrar() {
        return nombreMostrar;
    }

    public static TipoMedicion fromId(String id) {
        if (id == null) return null;
        try {
            int v = Integer.parseInt(id.trim());
            for (TipoMedicion t : values()) {
                if (t.id == v) return t;
            }
            return null;
        } catch (NumberFormatException e) {
            return null;
        }
    }
}

