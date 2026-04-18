package com.app.registroproduccion.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

public class BorradorMedicion implements Serializable {
    private final String id;
    private TipoMedicion tipo;
    private Maquina maquina;
    private BigDecimal[] valoresBoquillas;
    private Instant guardadoEn;

    public BorradorMedicion(TipoMedicion tipo, Maquina maquina, int numeroBoquillas) {
        this.id = UUID.randomUUID().toString();
        this.tipo = Objects.requireNonNull(tipo, "tipo");
        this.maquina = Objects.requireNonNull(maquina, "maquina");
        this.valoresBoquillas = new BigDecimal[numeroBoquillas];
        this.guardadoEn = Instant.now();
    }

    public String getId() {
        return id;
    }

    public TipoMedicion getTipo() {
        return tipo;
    }

    public void setTipo(TipoMedicion tipo) {
        this.tipo = tipo;
    }

    public Maquina getMaquina() {
        return maquina;
    }

    public void setMaquina(Maquina maquina) {
        this.maquina = maquina;
    }

    public BigDecimal[] getValoresBoquillas() {
        return valoresBoquillas;
    }

    public void setValoresBoquillas(BigDecimal[] valoresBoquillas) {
        this.valoresBoquillas = valoresBoquillas;
    }

    public Instant getGuardadoEn() {
        return guardadoEn;
    }

    public void touchGuardadoEn() {
        this.guardadoEn = Instant.now();
    }

    public int getNumeroBoquillas() {
        return valoresBoquillas == null ? 0 : valoresBoquillas.length;
    }

    public BorradorMedicion copy() {
        BorradorMedicion d = new BorradorMedicion(this.tipo, this.maquina, getNumeroBoquillas());
        d.valoresBoquillas = this.valoresBoquillas == null ? null : Arrays.copyOf(this.valoresBoquillas, this.valoresBoquillas.length);
        d.guardadoEn = this.guardadoEn;
        return d;
    }
}

