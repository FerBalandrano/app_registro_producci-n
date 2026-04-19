package com.app.registroproduccion.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public final class ValidacionMedicion {
    private ValidacionMedicion() {}

    public static class Resultado {
        private final BigDecimal[] valoresParseados;
        private final List<ErrorValidacion> errores;

        Resultado(BigDecimal[] valoresParseados, List<ErrorValidacion> errores) {
            this.valoresParseados = valoresParseados;
            this.errores = errores;
        }

        public BigDecimal[] getValoresParseados() {
            return valoresParseados;
        }

        public List<ErrorValidacion> getErrores() {
            return errores;
        }

        public boolean isOk() {
            return errores.isEmpty();
        }
    }

    public static Resultado validar(TipoMedicion tipo, Maquina maquina, String[] valoresRaw) {
        ReglaMedicion regla = ReglasMedicion.para(tipo);
        int numeroBoquillas = maquina.getNumeroBoquillas();

        List<ErrorValidacion> errores = new ArrayList<>();
        BigDecimal[] parseados = new BigDecimal[numeroBoquillas];

        for (int i = 0; i < numeroBoquillas; i++) {
            String campo = "n" + (i + 1);
            String raw = (valoresRaw != null && i < valoresRaw.length) ? valoresRaw[i] : null;
            if (raw == null || raw.trim().isEmpty()) {
                errores.add(new ErrorValidacion(campo, "Boquilla " + (i + 1) + ": valor requerido."));
                continue;
            }

            String normalizado = raw.trim().replace(",", ".");

            if (regla.isRequiereDecimal() && !normalizado.contains(".")) {
                errores.add(new ErrorValidacion(campo, "Boquilla " + (i + 1) + ": se requiere un número decimal (ej. 12.34)."));
                continue;
            }

            BigDecimal valor;
            try {
                valor = new BigDecimal(normalizado);
            } catch (NumberFormatException e) {
                errores.add(new ErrorValidacion(campo, "Boquilla " + (i + 1) + ": número inválido."));
                continue;
            }

            valor = valor.setScale(regla.getEscala(), RoundingMode.HALF_UP);

            if (valor.compareTo(regla.getMinIncl()) < 0 || valor.compareTo(regla.getMaxIncl()) > 0) {
                errores.add(new ErrorValidacion(
                        campo,
                        "Boquilla " + (i + 1) + ": fuera de rango normal (" + regla.getMinIncl() + " - " + regla.getMaxIncl() + " " + regla.getUnidad() + ")."
                ));
                continue;
            }

            parseados[i] = valor;
        }

        return new Resultado(parseados, errores);
    }
}

