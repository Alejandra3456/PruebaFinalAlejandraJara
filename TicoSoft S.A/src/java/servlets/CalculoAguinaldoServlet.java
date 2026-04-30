/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import Model.Empleado;
import Model.Salarios;
import modelDAO.EmpleadoDAO;
import modelDAO.SalariosDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author Usuario
 */
public class CalculoAguinaldoServlet extends HttpServlet {

    private EmpleadoDAO empleadoDAO;
    private SalariosDAO salariosDAO;

    @Override
    public void init() {
        empleadoDAO = new EmpleadoDAO();
        salariosDAO = new SalariosDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener lista de empleados
        List<Empleado> listaEmpleados = empleadoDAO.getAllEmpleados();
        request.setAttribute("empleados", listaEmpleados);

        // Redirigir al formulario de selección
        request.getRequestDispatcher("/ListaEmpleados.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Obtener parámetros del formulario
            String idEmpleadoStr = request.getParameter("id_empleado");
            String añoStr = request.getParameter("anio");

            // Validar que los parámetros no sean nulos o vacíos
            if (idEmpleadoStr == null || añoStr == null || idEmpleadoStr.isEmpty() || añoStr.isEmpty()) {
                request.setAttribute("error", "Debe seleccionar un empleado y un año");
                request.getRequestDispatcher("/error.jsp").forward(request, response);
                return;
            }

            int idEmpleado = Integer.parseInt(idEmpleadoStr);
            int anio = Integer.parseInt(añoStr);

            // Obtener información del empleado
            Empleado empleado = empleadoDAO.getEmpleadoById(idEmpleado);
            if (empleado == null) {
                request.setAttribute("error", "Empleado no encontrado");
                request.getRequestDispatcher("/error.jsp").forward(request, response);
                return;
            }

            // Obtener salarios del empleado para el año seleccionado
            List<Salarios> listaSalarios = salariosDAO.getSalariosByEmpleado_anio(idEmpleado, anio);

            // Validar si hay salarios registrados
            if (listaSalarios == null || listaSalarios.isEmpty()) {
                request.setAttribute("error", "No hay salarios registrados para el empleado " + empleado.getNombre() + " " + empleado.getApellido() + " en el año " + anio);
                request.setAttribute("empleado", empleado);
                request.setAttribute("anio", anio);
                request.getRequestDispatcher("/error.jsp").forward(request, response);
                return;
            }

            // Calcular el promedio de salarios
            double sumaSalarios = 0;
            for (Salarios salario : listaSalarios) {
                sumaSalarios += salario.getSalario_bruto();
            }
            double promedioSalarios = sumaSalarios / listaSalarios.size();

            // Calcular aguinaldo (promedio de salarios / 12 * meses trabajados)
            // En Costa Rica, el aguinaldo equivale a un mes de salario promedio por año trabajado
            // Se calcula como: (promedio salarios) / 12 * (meses trabajados en el año)
            // Como tomamos todos los meses con salario registrado, asumimos que trabajó todo el año
            double aguinaldo = promedioSalarios; // Un mes de salario promedio

            // Enviar datos al JSP de resultados
            request.setAttribute("empleado", empleado);
            request.setAttribute("anio", anio);
            request.setAttribute("listaSalarios", listaSalarios);
            request.setAttribute("promedioSalarios", promedioSalarios);
            request.setAttribute("aguinaldo", aguinaldo);

            request.getRequestDispatcher("/resultadoAguinaldo.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Error en el formato de los datos ingresados");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error al procesar la solicitud: " + e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    @Override
    public String getServletInfo() {
        return "Servlet para el cálculo del aguinaldo de empleados";
    }
}
