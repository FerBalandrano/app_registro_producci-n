package com.app.registroproduccion.persistence;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "measurement")
public class EntidadMedicion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "submission_id", nullable = false)
    private EntidadEnvio envio;

    @Column(name = "measurement_type", nullable = false, length = 50)
    private String tipoMedicion;

    @Column(name = "machine", nullable = false, length = 50)
    private String maquina;

    @Column(name = "saved_at", nullable = false)
    private Instant guardadoEn = Instant.now();

    @OneToMany(mappedBy = "medicion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EntidadValorBoquilla> valoresBoquillas = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public EntidadEnvio getEnvio() {
        return envio;
    }

    public void setEnvio(EntidadEnvio envio) {
        this.envio = envio;
    }

    public String getTipoMedicion() {
        return tipoMedicion;
    }

    public void setTipoMedicion(String tipoMedicion) {
        this.tipoMedicion = tipoMedicion;
    }

    public String getMaquina() {
        return maquina;
    }

    public void setMaquina(String maquina) {
        this.maquina = maquina;
    }

    public Instant getGuardadoEn() {
        return guardadoEn;
    }

    public void setGuardadoEn(Instant guardadoEn) {
        this.guardadoEn = guardadoEn;
    }

    public List<EntidadValorBoquilla> getValoresBoquillas() {
        return valoresBoquillas;
    }

    public void addValorBoquilla(EntidadValorBoquilla valor) {
        valor.setMedicion(this);
        valoresBoquillas.add(valor);
    }
}

