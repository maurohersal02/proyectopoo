/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Secundarios;

/**
 *
 * @author Alvaro
 */
public class Consultorio {
    private String codigo, especialidad, estado;
     public Consultorio(String codigo, String especialidad) {
        this.codigo = codigo;
        this.especialidad = especialidad;
        this.estado = "Disponible";   
    }


    public String getCodigo() {
        return codigo;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }


    public void marcarOcupado() {
        this.estado = "Ocupado";
    }

    public void marcarDisponible() {
        this.estado = "Disponible";
    }

    public void marcarMantenimiento() {
        this.estado = "Mantenimiento";
    }

    @Override
    public String toString() {
        return codigo + " (" + especialidad + ") - " + estado;
    }
}
