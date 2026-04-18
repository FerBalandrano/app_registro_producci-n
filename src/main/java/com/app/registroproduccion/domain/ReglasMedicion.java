package com.app.registroproduccion.domain;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

/**
 * Configuración central de validaciones por Medición.
 * Ajusta min/max/unidad/decimales aquí para cada caso de uso.
 */
public final class ReglasMedicion {
    private static final Map<TipoMedicion, ReglaMedicion> REGLAS = new EnumMap<>(TipoMedicion.class);

    static {
        // Valores ejemplo (MVP). Edita rangos según tu proceso real.
        REGLAS.put(TipoMedicion.MEDICION_1, new ReglaMedicion(true, 2, bd("195.00"), bd("220.00"), "ml"));
        REGLAS.put(TipoMedicion.MEDICION_2, new ReglaMedicion(true, 2, bd("0.50"), bd("5.00"), "mm"));
        REGLAS.put(TipoMedicion.MEDICION_3, new ReglaMedicion(true, 2, bd("0.50"), bd("5.00"), "mm"));
        REGLAS.put(TipoMedicion.MEDICION_4, new ReglaMedicion(true, 2, bd("10.00"), bd("50.00"), "g"));
    }

    private ReglasMedicion() {}

    public static ReglaMedicion para(TipoMedicion tipo) {
        ReglaMedicion regla = (tipo == null) ? null : REGLAS.get(tipo);
        if (regla == null) {
            // Fallback seguro para no aceptar valores fuera de control.
            return new ReglaMedicion(true, 2, bd("0.00"), bd("999999.99"), "");
        }
        return regla;
    }

    private static BigDecimal bd(String v) {
        return new BigDecimal(v);
    }
}

