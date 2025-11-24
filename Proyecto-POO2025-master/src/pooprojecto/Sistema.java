/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pooprojecto;

import Controller.GestionAdmisiones;
import Controller.GestionCita;
import Controller.GestionConsulta;
import Controller.GestionConsultorio;
import Controller.GestionFactura;
import Controller.GestionHistoriaClinica;
import Controller.GestionOrdenes;
import Controller.GestionPacientes;
import Controller.GestionReportes;
import Controller.GestionUsuarios;
import Model.Usuario;

/**
 *
 * @author Alvaro
 */
public class Sistema {
    static GestionUsuarios gestionEmpleados;
    static GestionFactura gestionFacturas;
    static GestionPacientes gestionPacientes;
    static GestionConsultorio gestionConsultorios;
    static GestionCita gestionCitas;
    static GestionConsulta gestionConsultas;
    static GestionOrdenes gestionOrdenes;
    static GestionHistoriaClinica gestionHistorias;
    static GestionAdmisiones gestionAdmisiones;
    static GestionReportes gestionReportes;
    
    static void InicializarVariables(){
        gestionEmpleados = new GestionUsuarios();
        gestionFacturas = new GestionFactura();
        gestionPacientes = new GestionPacientes();
        gestionConsultorios = new GestionConsultorio();
        gestionCitas = new GestionCita();
        gestionConsultas = new GestionConsulta();
        gestionOrdenes = new GestionOrdenes();
        gestionHistorias = new GestionHistoriaClinica();
        gestionAdmisiones = new GestionAdmisiones();
        gestionReportes = new GestionReportes();
    }
    private Usuario[] Usuarios;
    private int nroUsuarios;

    
    public Sistema() {
        this.Usuarios = new Usuario[100];
        this.nroUsuarios = 0;
    }

    public GestionUsuarios getGestionEmpleados() {
        return gestionEmpleados;
    }

    public GestionFactura getGestionFacturas() {
        return gestionFacturas;
    }

    public GestionPacientes getGestionPacientes() {
        return gestionPacientes;
    }

    public GestionConsultorio getGestionConsultorios() {
        return gestionConsultorios;
    }

    public GestionCita getGestionCitas() {
        return gestionCitas;
    }

    public GestionConsulta getGestionConsultas() {
        return gestionConsultas;
    }

    public GestionOrdenes getGestionOrdenes() {
        return gestionOrdenes;
    }

    public GestionHistoriaClinica getGestionHistorias() {
        return gestionHistorias;
    }

    public GestionAdmisiones getGestionAdmisiones() {
        return gestionAdmisiones;
    }

    public GestionReportes getGestionReportes() {
        return gestionReportes;
    }


}
