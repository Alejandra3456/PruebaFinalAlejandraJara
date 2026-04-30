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
public class Salarios {

    //variables
    private int id_salario;
    private int id_empleado;
    private int anio;
    private int mes;
    private double salario_bruto;
    private Date fecha_registro;

    //método cnstructor
    public Salarios(int id_salario, int id_empleado, int anio, int mes, double salario_bruto, Date fecha_registro) {
        this.id_salario = id_salario;
        this.id_empleado = id_empleado;
        this.anio = anio;
        this.mes = mes;
        this.salario_bruto = salario_bruto;
        this.fecha_registro = fecha_registro;
    }

    //constructor vacío
    public Salarios() {

    }

    //metodos get
    public int getId_salario() {
        return id_salario;
    }

    public int getId_empleado() {
        return id_empleado;
    }

    public int getAnio() {
        return anio;
    }

    public int getMes() {
        return mes;
    }

    public double getSalario_bruto() {
        return salario_bruto;
    }

    public Date getFecha_registro() {
        return fecha_registro;
    }

    //métodos set
    public void setId_salario(int id_salario) {
        this.id_salario = id_salario;
    }

    public void setId_empleado(int id_empleado) {
        this.id_empleado = id_empleado;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public void setSalario_bruto(double salario_bruto) {
        this.salario_bruto = salario_bruto;
    }

    public void setFecha_registro(Date fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

}
