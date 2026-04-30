<%-- 
    Document   : error
    Created on : 29 abr 2026
    Author     : Usuario
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="Model.Empleado"%>

<%
    String error = (String) request.getAttribute("error");
    if (error == null) {
        error = "Ha ocurrido un error inesperado.";
    }
    Empleado empleado = (Empleado) request.getAttribute("empleado");
    Integer anio = (Integer) request.getAttribute("anio");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Error - Cálculo de Aguinaldo</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                background-color: #f4f4f4;
                margin: 0;
                padding: 20px;
            }
            .container {
                max-width: 600px;
                margin: 50px auto;
                background-color: white;
                padding: 30px;
                border-radius: 10px;
                box-shadow: 0 0 10px rgba(0,0,0,0.1);
                text-align: center;
            }
            h1 {
                color: #e74c3c;
                margin-bottom: 20px;
            }
            .error-icon {
                font-size: 60px;
                color: #e74c3c;
                margin-bottom: 20px;
            }
            .error-message {
                background-color: #ffe6e6;
                padding: 15px;
                border-radius: 8px;
                margin: 20px 0;
                color: #c0392b;
                font-weight: bold;
            }
            .info {
                background-color: #e8f4f8;
                padding: 10px;
                border-radius: 8px;
                margin: 15px 0;
                color: #2c3e50;
            }
            .btn {
                display: inline-block;
                background-color: #3498db;
                color: white;
                padding: 10px 20px;
                text-decoration: none;
                border-radius: 5px;
                margin: 10px;
            }
            .btn:hover {
                background-color: #2980b9;
            }
            .btn-volver {
                background-color: #6c757d;
            }
            .btn-volver:hover {
                background-color: #5a6268;
            }
        </style>
    </head>
    <body>
        <div class="container">
            <div class="error-icon">⚠️</div>
            <h1>Error</h1>
            
            <div class="error-message">
                <%= error %>
            </div>
            
            <% if (empleado != null && anio != null) { %>
            <div class="info">
                <p><strong>Empleado:</strong> <%= empleado.getNombre() %> <%= empleado.getApellido() %></p>
                <p><strong>Año seleccionado:</strong> <%= anio %></p>
                <p><strong>Sugerencia:</strong> Registre salarios para este empleado en el año seleccionado.</p>
            </div>
            <% } %>
            
            <div>
                <a href="CalculoAguinaldoServlet" class="btn">Volver a seleccionar</a>
                <a href="index.html" class="btn btn-volver">Volver al inicio</a>
            </div>
        </div>
    </body>
</html>