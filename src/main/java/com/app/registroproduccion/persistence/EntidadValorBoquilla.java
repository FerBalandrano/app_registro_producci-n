package com.app.registroproduccion.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "nozzle_value")
public class EntidadValorBoquilla {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "measurement_id", nullable = false)
    private EntidadMedicion medicion;

    @Column(name = "nozzle_number", nullable = false)
    private int numeroBoquilla;

    @Column(name = "value", nullable = false, precision = 12, scale = 4)
    private BigDecimal valor;

    public Long getId() {
        return id;
    }

    public EntidadMedicion getMedicion() {
        return medicion;
    }

    public void setMedicion(EntidadMedicion medicion) {
        this.medicion = medicion;
    }

    public int getNumeroBoquilla() {
        return numeroBoquilla;
    }

    public void setNumeroBoquilla(int numeroBoquilla) {
        this.numeroBoquilla = numeroBoquilla;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
}

