<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%
    // Evitamos pasar texto con acentos por parámetros GET (causa típica de "MediciÃ³n").
    // Con el id derivamos el nombre en el servidor.
    String idMedicion = request.getParameter("idMedicion");
    String nombreMedicion;
    if ("1".equals(idMedicion)) nombreMedicion = "Medición 1";
    else if ("2".equals(idMedicion)) nombreMedicion = "Medición 2";
    else if ("3".equals(idMedicion)) nombreMedicion = "Medición 3";
    else if ("4".equals(idMedicion)) nombreMedicion = "Medición 4";
    else nombreMedicion = "Medición";
%>
<!DOCTYPE html>
<html>
<head>
    <title>Seleccionar Máquina</title>
    <meta charset="UTF-8">
</head>
<body>
    <h2>Has seleccionado: <%= nombreMedicion %></h2>
    <h3>Selecciona máquina:</h3>
    
    <form action="form.jsp" method="GET">
        <input type="hidden" name="idMedicion" value="<%= idMedicion %>">
        <%-- Solo IDs en la URL: evita corrupción UTF-8 en query string (Máquina/Medición) --%>
        <button type="submit" name="idMaquina" value="1" style="padding: 15px; font-size: 16px;">Máquina 1 (12 Boquillas)</button>
        <button type="submit" name="idMaquina" value="2" style="padding: 15px; font-size: 16px;">Máquina 2 (16 Boquillas)</button>
    </form>
    <br>
    <a href="index.jsp">Volver al inicio</a>
</body>
</html>

