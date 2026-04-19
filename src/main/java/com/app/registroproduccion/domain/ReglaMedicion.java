package com.app.registroproduccion.domain;

import java.math.BigDecimal;

public final class ReglaMedicion {
    private final boolean requiereDecimal;
    private final int escala;
    private final BigDecimal minIncl;
    private final BigDecimal maxIncl;
    private final String unidad;

    public ReglaMedicion(boolean requiereDecimal, int escala, BigDecimal minIncl, BigDecimal maxIncl, String unidad) {
        this.requiereDecimal = requiereDecimal;
        this.escala = escala;
        this.minIncl = minIncl;
        this.maxIncl = maxIncl;
        this.unidad = unidad;
    }

    public boolean isRequiereDecimal() {
        return requiereDecimal;
    }

    public int getEscala() {
        return escala;
    }

    public BigDecimal getMinIncl() {
        return minIncl;
    }

    public BigDecimal getMaxIncl() {
        return maxIncl;
    }

    public String getUnidad() {
        return unidad;
    }
}

