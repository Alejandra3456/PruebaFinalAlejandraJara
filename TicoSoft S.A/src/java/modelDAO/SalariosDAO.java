/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelDAO;

import DB.Database;
import Model.Salarios;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Usuario
 */
public class SalariosDAO {

    //crud metodos (el mostrar lista siempre será el primer metodo a mostrar)
    public List<Salarios> getAllSalarios() {

        try {
            //creamos nuestra lista de salarios
            List<Salarios> listaSalarios = new ArrayList<>();

            //creamos nuestra instancia a database
            Database db = new Database();
            Connection conn = db.getConnection();

            if (conn == null) {
                System.out.println("La conexión es NULL");
                return new ArrayList<>();
            }

            //creamos nuestro prepared statement
            PreparedStatement pstat = conn.prepareStatement("SELECT * FROM Salarios");
            ResultSet rs = pstat.executeQuery();

            //creamos el while para recorrer toda la matriz de resultset
            while (rs.next()) {

                Salarios salario = new Salarios();

                //no incluimos el ID por que se creará en la base de datos
                salario.setId_salario(rs.getInt("id_salario"));
                salario.setId_empleado(rs.getInt("id_empleado"));
                salario.setAnio(rs.getInt("anio"));
                salario.setMes(rs.getInt("mes"));
                salario.setSalario_bruto(rs.getDouble("salario_bruto"));
                salario.setFecha_registro(rs.getDate("fecha_registro"));

                //agregamos cada salario creado a la lista
                listaSalarios.add(salario);

            }

            //afuera del while
            db.Close();
            return listaSalarios;
        } catch (SQLException ex) {
            System.getLogger(SalariosDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    //crear un salario
    public void insertSalario(Salarios salario) {
        //creamos fuera del try catch la instancia de coneccion por que estamos usando dos metodos (actualizar y cerrar conección)
        Database db = new Database();
        Connection conn = db.getConnection();
        try {
            //creamos nuestro prepare statement
            PreparedStatement pstat = conn.prepareStatement("INSERT INTO Salarios (id_empleado, anio, mes, salario_bruto) VALUES (?, ?, ?, ?);");
            pstat.setInt(1, salario.getId_empleado());
            pstat.setInt(2, salario.getAnio());
            pstat.setInt(3, salario.getMes());
            pstat.setDouble(4, salario.getSalario_bruto());
            pstat.executeUpdate();

        } catch (SQLException ex) {
            System.getLogger(SalariosDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        db.Close();

    }

    //editar un salario
    public void updateSalario(Salarios salario) {
        Database db = new Database();
        Connection conn = db.getConnection();
        try {

            PreparedStatement pstat = conn.prepareStatement("UPDATE Salarios SET id_empleado = ?, anio = ?, mes = ?, salario_bruto = ? WHERE id_salario = ?;");
            pstat.setInt(1, salario.getId_empleado());
            pstat.setInt(2, salario.getAnio());
            pstat.setInt(3, salario.getMes());
            pstat.setDouble(4, salario.getSalario_bruto());
            pstat.setInt(5, salario.getId_salario());

            pstat.executeUpdate();

        } catch (SQLException ex) {
            System.getLogger(SalariosDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        db.Close();

    }

    //buscar un solo salario por ID
    public Salarios getSalarioById(int ID) {
        //instancia del database
        Database db = new Database();
        Connection conn = db.getConnection();
        try {

            PreparedStatement pstat = conn.prepareStatement("SELECT * FROM Salarios WHERE id_salario = ?;");
            pstat.setInt(1, ID);
            ResultSet rs = pstat.executeQuery();

            //creamos el while para recorrer toda la matriz de resultset
            while (rs.next()) {

                Salarios salario = new Salarios();

                salario.setId_salario(rs.getInt("id_salario"));
                salario.setId_empleado(rs.getInt("id_empleado"));
                salario.setAnio(rs.getInt("anio"));
                salario.setMes(rs.getInt("mes"));
                salario.setSalario_bruto(rs.getDouble("salario_bruto"));
                salario.setFecha_registro(rs.getDate("fecha_registro"));

                //cerramos la base de datos
                db.Close();
                return salario;
            }
            db.Close();
            return null;

        } catch (SQLException ex) {
            System.getLogger(SalariosDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
    }

    //buscar salarios por id_empleado
    public List<Salarios> getSalariosByEmpleadoId(int id_empleado) {
        Database db = new Database();
        Connection conn = db.getConnection();
        List<Salarios> listaSalarios = new ArrayList<>();
        try {

            PreparedStatement pstat = conn.prepareStatement("SELECT * FROM Salarios WHERE id_empleado = ? ORDER BY anio DESC, mes DESC;");
            pstat.setInt(1, id_empleado);
            ResultSet rs = pstat.executeQuery();

            while (rs.next()) {
                Salarios salario = new Salarios();
                salario.setId_salario(rs.getInt("id_salario"));
                salario.setId_empleado(rs.getInt("id_empleado"));
                salario.setAnio(rs.getInt("anio"));
                salario.setMes(rs.getInt("mes"));
                salario.setSalario_bruto(rs.getDouble("salario_bruto"));
                salario.setFecha_registro(rs.getDate("fecha_registro"));
                listaSalarios.add(salario);
            }
            db.Close();
            return listaSalarios;

        } catch (SQLException ex) {
            System.getLogger(SalariosDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
    }

    //eliminar salario
    public void eliminarSalario(int ID) {
        Database db = new Database();
        Connection conn = db.getConnection();
        try {
            PreparedStatement pstat = conn.prepareStatement("DELETE FROM Salarios WHERE id_salario = ?;");
            pstat.setInt(1, ID);
            pstat.executeUpdate();
            db.Close();
        } catch (SQLException ex) {
            System.getLogger(SalariosDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    // Buscar salarios por empleado y año específico
    public List<Salarios> getSalariosByEmpleado_anio(int id_empleado, int anio) {
        Database db = new Database();
        Connection conn = db.getConnection();
        List<Salarios> listaSalarios = new ArrayList<>();
        try {

            PreparedStatement pstat = conn.prepareStatement(
                    "SELECT * FROM Salarios WHERE id_empleado = ? AND anio = ? ORDER BY mes ASC"
            );
            pstat.setInt(1, id_empleado);
            pstat.setInt(2, anio);
            ResultSet rs = pstat.executeQuery();

            while (rs.next()) {
                Salarios salario = new Salarios();
                salario.setId_salario(rs.getInt("id_salario"));
                salario.setId_empleado(rs.getInt("id_empleado"));
                salario.setAnio(rs.getInt("anio"));
                salario.setMes(rs.getInt("mes"));
                salario.setSalario_bruto(rs.getDouble("salario_bruto"));
                salario.setFecha_registro(rs.getDate("fecha_registro"));
                listaSalarios.add(salario);
            }
            db.Close();
            return listaSalarios;

        } catch (SQLException ex) {
            System.getLogger(SalariosDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }
}
