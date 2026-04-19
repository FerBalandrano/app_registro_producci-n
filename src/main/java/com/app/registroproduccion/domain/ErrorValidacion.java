package com.app.registroproduccion.domain;

import java.io.Serializable;

public class ErrorValidacion implements Serializable {
    private final String campo;
    private final String mensaje;

    public ErrorValidacion(String campo, String mensaje) {
        this.campo = campo;
        this.mensaje = mensaje;
    }

    public String getCampo() {
        return campo;
    }

    public String getMensaje() {
        return mensaje;
    }
}

