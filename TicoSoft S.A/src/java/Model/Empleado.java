/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;

/**
 *
 * @author Usuario
 */
public class Empleado {

    //variables
    private int id_empleado;
    private String cedula;
    private String nombre;
    private String apellido;
    private Date fecha_ingreso;
    private String estado;

    //método constructor
    public Empleado(int id_empleado, String cedula, String nombre, String apellido, Date fecha_ingreso, String estado) {
        this.id_empleado = id_empleado;
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fecha_ingreso = fecha_ingreso;
        this.estado = estado;
    }

    //constructor vacío 
    public Empleado() {

    }

    //métodos get 
    public int getId_empleado() {
        return id_empleado;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public Date getFecha_ingreso() {
        return fecha_ingreso;
    }

    public String getEstado() {
        return estado;
    }

    //métodos set
    public void setId_empleado(int id_empleado) {
        this.id_empleado = id_empleado;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setFecha_ingreso(Date fecha_ingreso) {
        this.fecha_ingreso = fecha_ingreso;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}
