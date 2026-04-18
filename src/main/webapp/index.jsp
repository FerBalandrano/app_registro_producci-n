<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Registro Producción - Inicio</title>
        <meta charset="UTF-8">
        <style>
            .btn {
                padding: 20px;
                margin: 10px;
                font-size: 18px;
                cursor: pointer;
            }
        </style>
    </head>
    <body>
        <h1>Sistema de Captura de Producción</h1>
        <h3>Selecciona medición a registrar:</h3>

        <form action="SeleccionMaquina.jsp" method="GET">
            <button class="btn" type="submit" name="idMedicion" value="1">Medición 1</button>
            <button class="btn" type="submit" name="idMedicion" value="2">Medición 2</button>
            <button class="btn" type="submit" name="idMedicion" value="3">Medición 3</button>
            <button class="btn" type="submit" name="idMedicion" value="4">Medición 4</button>
        </form>
    </body>
</html>