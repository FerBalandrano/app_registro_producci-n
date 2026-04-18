package com.app.registroproduccion.web;

import com.app.registroproduccion.domain.BorradorMedicion;

import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class AlmacenBorradores {
    private AlmacenBorradores() {}

    @SuppressWarnings("unchecked")
    public static List<BorradorMedicion> getBorradores(HttpSession session) {
        Object v = session.getAttribute(ClavesSesion.BORRADORES);
        if (v instanceof List) {
            return (List<BorradorMedicion>) v;
        }
        List<BorradorMedicion> borradores = new ArrayList<>();
        session.setAttribute(ClavesSesion.BORRADORES, borradores);
        return borradores;
    }

    public static Optional<BorradorMedicion> findById(HttpSession session, String id) {
        if (id == null) return Optional.empty();
        return getBorradores(session).stream().filter(d -> id.equals(d.getId())).findFirst();
    }

    public static void upsert(HttpSession session, BorradorMedicion borrador) {
        List<BorradorMedicion> borradores = getBorradores(session);
        for (int i = 0; i < borradores.size(); i++) {
            if (borradores.get(i).getId().equals(borrador.getId())) {
                borradores.set(i, borrador);
                return;
            }
        }
        borradores.add(borrador);
    }

    public static void clearAll(HttpSession session) {
        session.removeAttribute(ClavesSesion.BORRADORES);
    }
}

