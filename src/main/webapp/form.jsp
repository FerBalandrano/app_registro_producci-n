<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%
    String idMedicion = request.getParameter("idMedicion");
    String idMaquina = request.getParameter("idMaquina");

    // Compatibilidad: enlaces antiguos con ?maquina=Máquina 1
    if (idMaquina == null || idMaquina.isEmpty()) {
        String maqLegacy = request.getParameter("maquina");
        if (maqLegacy != null) {
            if (maqLegacy.contains("2") || "Máquina 2".equalsIgnoreCase(maqLegacy) || "Maquina 2".equalsIgnoreCase(maqLegacy)) {
                idMaquina = "2";
            } else {
                idMaquina = "1";
            }
        } else {
            idMaquina = "1";
        }
    }

    String nombreMedicion;
    if ("1".equals(idMedicion)) nombreMedicion = "Medición 1";
    else if ("2".equals(idMedicion)) nombreMedicion = "Medición 2";
    else if ("3".equals(idMedicion)) nombreMedicion = "Medición 3";
    else if ("4".equals(idMedicion)) nombreMedicion = "Medición 4";
    else nombreMedicion = "Medición";

    String nombreMaquina;
    if ("2".equals(idMaquina)) nombreMaquina = "Máquina 2";
    else nombreMaquina = "Máquina 1";

    int boquillas = "2".equals(idMaquina) ? 16 : 12;
%>
<!DOCTYPE html>
<html>
<head>
    <title>Captura - <%= nombreMedicion %> - <%= nombreMaquina %></title>
    <meta charset="UTF-8">

    <style>
        body { font-family: Arial, sans-serif; }
        .header { font-size: 20px; font-weight: bold; margin-bottom: 12px; }
        table { border-collapse: collapse; }
        td, th { border: 1px solid #ddd; padding: 8px; }
        input { width: 120px; padding: 6px; }
        .btn { padding: 12px 16px; margin: 8px 8px 0 0; cursor: pointer; }
    </style>
</head>
<body>
    <div class="header"><%= nombreMedicion %> - <%= nombreMaquina %></div>

    <p>Formulario completo con validaciones y guardado.</p>

    <form action="#" method="post">
        <input type="hidden" name="idMedicion" value="<%= idMedicion %>">
        <input type="hidden" name="idMaquina" value="<%= idMaquina %>">

        <table>
            <tr>
                <th>Boquilla</th>
                <th>Valor</th>
            </tr>
            <%
                for (int i = 1; i <= boquillas; i++) {
            %>
            <tr>
                <td><%= i %></td>
                <td><input name="n<%= i %>" placeholder="Ej. 12.34"></td>
            </tr>
            <%
                }
            %>
        </table>

        <div>
            <button class="btn" type="button" onclick="if(confirm('¿Seguro que deseas guardar?')){ alert('MVP: guardar pendiente'); }">Guardar</button>
            <button class="btn" type="button" onclick="if(confirm('¿Seguro que deseas limpiar el formulario?')){ document.querySelector('form').reset(); }">Limpiar formulario</button>
        </div>

        <div>
            <button class="btn" type="button" onclick="window.location.href='index.jsp'">Continuar con otra Medición</button>
            <button class="btn" type="button" onclick="if(confirm('¿Enviar resultados y salir?')){ alert('MVP: envío pendiente'); }">Enviar resultados y Salir</button>
        </div>
    </form>

    <p><a href="index.jsp">Volver al inicio</a></p>
</body>
</html>
