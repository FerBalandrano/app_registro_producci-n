package com.app.registroproduccion.persistence;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "submission")
public class EntidadEnvio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "submitted_at", nullable = false)
    private Instant enviadoEn = Instant.now();

    @OneToMany(mappedBy = "envio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EntidadMedicion> mediciones = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public Instant getEnviadoEn() {
        return enviadoEn;
    }

    public void setEnviadoEn(Instant enviadoEn) {
        this.enviadoEn = enviadoEn;
    }

    public List<EntidadMedicion> getMediciones() {
        return mediciones;
    }

    public void addMedicion(EntidadMedicion medicion) {
        medicion.setEnvio(this);
        this.mediciones.add(medicion);
    }
}

