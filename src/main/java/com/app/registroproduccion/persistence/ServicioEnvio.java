package com.app.registroproduccion.persistence;

import com.app.registroproduccion.domain.BorradorMedicion;

import java.util.List;

public class ServicioEnvio {

    public Long guardarEnvio(List<BorradorMedicion> borradores) {
        // Modo MVP sin base de datos: no persistimos todavía.
        // Se reactiva cuando volvamos a habilitar JPA (persistence.xml + datasource).
        return null;
    }
}
