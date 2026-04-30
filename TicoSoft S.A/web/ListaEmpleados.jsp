<%-- 
    Document   : seleccionarEmpleado
    Created on : 29 abr 2026
    Author     : Usuario
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="Model.Empleado"%>

<%
    List<Empleado> listaEmpleados = (List<Empleado>) request.getAttribute("empleados");
    if (listaEmpleados == null) {
        listaEmpleados = new java.util.ArrayList<>();
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cálculo de Aguinaldo - Seleccionar Empleado</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                background-color: #f4f4f4;
                margin: 0;
                padding: 20px;
            }
            .container {
                max-width: 500px;
                margin: 50px auto;
                background-color: white;
                padding: 30px;
                border-radius: 10px;
                box-shadow: 0 0 10px rgba(0,0,0,0.1);
            }
            h1 {
                color: #2c3e50;
                text-align: center;
                margin-bottom: 30px;
            }
            label {
                display: block;
                margin-bottom: 8px;
                font-weight: bold;
                color: #555;
            }
            select {
                width: 100%;
                padding: 10px;
                margin-bottom: 20px;
                border: 1px solid #ddd;
                border-radius: 5px;
                font-size: 16px;
                box-sizing: border-box;
            }
            input[type="submit"] {
                background-color: #3498db;
                color: white;
                padding: 12px 20px;
                border: none;
                border-radius: 5px;
                cursor: pointer;
                font-size: 16px;
                width: 100%;
            }
            input[type="submit"]:hover {
                background-color: #2980b9;
            }
            .error {
                color: red;
                text-align: center;
                margin-bottom: 20px;
                padding: 10px;
                background-color: #ffe6e6;
                border-radius: 5px;
            }
            .mensaje {
                text-align: center;
                color: #666;
                padding: 20px;
            }
            table {
                width: 100%;
                border-collapse: collapse;
                margin-top: 20px;
            }
            th, td {
                padding: 10px;
                text-align: left;
                border-bottom: 1px solid #ddd;
            }
            th {
                background-color: #3498db;
                color: white;
            }
            tr:hover {
                background-color: #f5f5f5;
            }
        </style>
    </head>
    <body>
        <div class="container">
            <h1>Cálculo de Aguinaldo</h1>

            <% if (listaEmpleados.isEmpty()) { %>
            <div class="mensaje">
                <p>No hay empleados registrados en el sistema.</p>
                <p>Por favor, registre empleados antes de calcular aguinaldos.</p>
            </div>
            <% } else { %>
            <form action="CalculoAguinaldoServlet" method="POST">
                <label for="id_empleado">Seleccione el empleado:</label>
                <select name="id_empleado" id="id_empleado" required>
                    <option value="">-- Seleccione un empleado --</option>
                    <% for (Empleado empleado : listaEmpleados) {%>
                    <option value="<%= empleado.getId_empleado()%>">
                        <%= empleado.getId_empleado()%> - <%= empleado.getNombre()%> <%= empleado.getApellido()%> - <%= empleado.getCedula()%>
                    </option>
                    <% } %>
                </select>

                <label for="anio">Seleccione el año:</label>
                <select name="anio" id="anio" required>
                    <option value="">-- Seleccione un año --</option>
                    <option value="2022">2022</option>
                    <option value="2023">2023</option>
                    <option value="2024">2024</option>
                    <option value="2025">2025</option>
                    <option value="2026">2026</option>
                </select>

                <input type="submit" value="Calcular Aguinaldo">
            </form>
            <% } %>

            <div style="margin-top: 20px; text-align: center; font-size: 12px; color: #999;">
                <p>Sistema de Cálculo de Aguinaldo - TicoSoft S.A.</p>
            </div>
        </div>

        <!-- Mostrar tabla de empleados para referencia -->
        <% if (!listaEmpleados.isEmpty()) { %>
        <div class="container" style="margin-top: 20px;">
            <h2 style="text-align: center;">Lista de Empleados Registrados</h2>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Cédula</th>
                        <th>Nombre</th>
                        <th>Apellido</th>
                        <th>Fecha Ingreso</th>
                        <th>Estado</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Empleado empleado : listaEmpleados) {%>
                    <tr>
                        <td><%= empleado.getId_empleado()%></td>
                        <td><%= empleado.getCedula()%></td>
                        <td><%= empleado.getNombre()%></td>
                        <td><%= empleado.getApellido()%></td>
                        <td><%= empleado.getFecha_ingreso()%></td>
                        <td><%= empleado.getEstado()%></td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
        <% }%>
    </body>
</html>