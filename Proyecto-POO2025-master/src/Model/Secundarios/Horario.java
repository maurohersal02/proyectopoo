/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Secundarios;

/**
 *
 * @author leonardorodriguez
 */
public class Horario {
    private String medicoID;
    private String consultorio;
    private String fecha;
    private String horaInicio;
    private String horaFin;

    public Horario(String medicoID, String consultorio, String fecha, String horaInicio, String horaFin) {
        this.medicoID = medicoID;
        this.consultorio = consultorio;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public String getMedicoID() {
        return medicoID;
    }

    public String getConsultorio() {
        return consultorio;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }
}
