/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelDAO;

import DB.Database;
import Model.Empleado;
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
public class EmpleadoDAO {

    //crud metodos (el mostrar lista siempre será el primer metodo a mostrar
    public List<Empleado> getAllEmpleados() {

        try {
            //creamos nuestra lista de libros
            List<Empleado> listaEmpleado = new ArrayList<>();

            //creamos nuestra instancia a database
            Database db = new Database();
            Connection conn = db.getConnection();

            if (conn == null) {
                System.out.println("La conexión es NULL");
                return new ArrayList<>();
            }

            //creamos nuestro prepared statement
            PreparedStatement pstat = conn.prepareStatement("SELECT * FROM Empleados");
            ResultSet rs = pstat.executeQuery();

            //creamos el while para recorrer toda la matriz de resultset
            while (rs.next()) {

                Empleado empleado = new Empleado();

                //no incluimos el ID por que se creará en la base de datos
                empleado.setId_empleado(rs.getInt("id_empleado"));
                empleado.setCedula(rs.getString("cedula"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setApellido(rs.getString("apellido"));
                empleado.setFecha_ingreso(rs.getDate("fecha_ingreso"));
                empleado.setEstado(rs.getString("estado"));

                //agregamos cada empleado creado a la lista
                listaEmpleado.add(empleado);

            }

            //afuera del while
            db.Close();
            return listaEmpleado;
        } catch (SQLException ex) {
            System.getLogger(EmpleadoDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    //crear un libro
    public void insertEmpleado(Empleado empleado) {
        //creamos fuera del try catch la instancia de coneccion por que estamos usando dos metodos (actualizar y cerrar conección)
        Database db = new Database();
        Connection conn = db.getConnection();
        try {
            //creamos nuestro prepare statement
            PreparedStatement pstat = conn.prepareStatement("INSERT INTO Empleados (cedula, nombre, apellido, fecha_ingreso, estado) VALUES (?, ?, ?, ?, ? );");
            pstat.setString(1, empleado.getCedula());
            pstat.setString(2, empleado.getNombre());
            pstat.setString(3, empleado.getApellido());
            pstat.setDate(4, new java.sql.Date(empleado.getFecha_ingreso().getTime()));
            pstat.setString(5, empleado.getEstado());
            pstat.executeUpdate();

        } catch (SQLException ex) {
            System.getLogger(EmpleadoDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        db.Close();

    }

    //editar un empleado
    public void updateEmpleado(Empleado empleado) {
        Database db = new Database();
        Connection conn = db.getConnection();
        try {

            PreparedStatement pstat = conn.prepareStatement("UPDATE Empleados SET cedula = ? , nombre = ?, apellido = ? , fecha_ingreso = ? , estado = ? WHERE id_empleado = ?;");
            pstat.setString(1, empleado.getCedula());
            pstat.setString(2, empleado.getNombre());
            pstat.setString(3, empleado.getApellido());
            pstat.setDate(4, new java.sql.Date(empleado.getFecha_ingreso().getTime()));
            pstat.setString(5, empleado.getEstado());
            pstat.setInt(6, empleado.getId_empleado());

            pstat.executeUpdate();

        } catch (SQLException ex) {
            System.getLogger(EmpleadoDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        db.Close();

    }

    //buscar un solo empleado
    public Empleado getEmpleadoById(int ID) {
        //instancia del database
        Database db = new Database();
        Connection conn = db.getConnection();
        try {

            PreparedStatement pstat = conn.prepareStatement("SELECT * FROM Empleados WHERE id_empleado= ?;");
            pstat.setInt(1, ID);
            ResultSet rs = pstat.executeQuery();

            //creamos el while para recorrer toda la matriz de resultset
            while (rs.next()) {

                Empleado empleado = new Empleado();

                empleado.setId_empleado(rs.getInt("id_empleado"));
                empleado.setCedula(rs.getString("cedula"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setApellido(rs.getString("apellido"));
                empleado.setFecha_ingreso(rs.getDate("fecha_ingreso"));
                empleado.setEstado(rs.getString("estado"));

                //cerramos la base de datos
                db.Close();
                return empleado;
            }
            db.Close();
            return null;

        } catch (SQLException ex) {
            System.getLogger(EmpleadoDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
    }

    //eliminar empleado
    public void eliminarEmpleado(int ID) {
        Database db = new Database();
        Connection conn = db.getConnection();
        try {
            PreparedStatement pstat = conn.prepareStatement("DELETE FROM Empleados WHERE id_empleado = ?;");
            pstat.setInt(1, ID);
            pstat.executeUpdate();
            db.Close();
        } catch (SQLException ex) {
            System.getLogger(EmpleadoDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    
}
