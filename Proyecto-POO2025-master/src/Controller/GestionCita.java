/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Medico;
import Model.Secundarios.Cita;
import Model.Secundarios.Consultorio;
import Model.Secundarios.Paciente;

/**
 *
 * @author Alvaro
 */
public class GestionCita {
    private Cita[] citas;
    private int count;
    

    public GestionCita() {
        citas = new Cita[100];
        count = 0;
    }

     public boolean agregarCita(Cita c) {
        if (c == null) {
            return false;
        }
        if (!validarDisponibilidad(c.getMedico(), c.getConsultorio(), c.getFechaHora())) {
            return false;
        }
        if (c.getConsultorio() != null && !c.getConsultorio().getEstado().equalsIgnoreCase("Disponible")) {
            return false;
        }
        if (count < citas.length) {
            citas[count++] = c;
            return true;
        }
        return false;
    }

    public Cita buscarCita(String dniPaciente, String fechaHora) {
        for (int i = 0; i < count; i++) {
            Cita c = citas[i];
            if (c.getPaciente().getDni().equals(dniPaciente) &&
                c.getFechaHora().equals(fechaHora)) {
                return c;
            }
        }
        return null;
    }

    public boolean cancelarCita(String dniPaciente, String fechaHora) {
        Cita c = buscarCita(dniPaciente, fechaHora);
        if (c != null) {
            c.cancelar();
            return true;
        }
        return false;
    }

    public boolean actualizarEstado(String dniPaciente, String fechaHora, String nuevoEstado) {
        Cita c = buscarCita(dniPaciente, fechaHora);
        if (c != null) {
            if (nuevoEstado.equalsIgnoreCase("Confirmada")) {
                c.confirmar();
            } else if (nuevoEstado.equalsIgnoreCase("En sala")) {
                c.marcarEnSala();
            } else if (nuevoEstado.equalsIgnoreCase("Atendida")) {
                c.marcarAtendida();
            } else if (nuevoEstado.equalsIgnoreCase("No show")) {
                c.marcarNoShow();
            } else if (nuevoEstado.equalsIgnoreCase("Cancelada")) {
                c.cancelar();
            }
            return true;
        }
        return false;
    }
    
    public Cita[] listarCitas() {
        return citas;
    }

    public boolean validarDisponibilidad(Medico medico, Consultorio consultorio, String fechaHora) {

        for (int i = 0; i < count; i++) {
            Cita c = citas[i];

            if (c.getMedico().equals(medico) &&
                c.getFechaHora().equals(fechaHora) &&
                !c.getEstado().equals("Cancelada")) {
                return false;
            }

            if (c.getConsultorio().equals(consultorio) &&
                c.getFechaHora().equals(fechaHora) &&
                !c.getEstado().equals("Cancelada")) {
                return false;
            }
        }

        return true;
    }

    public Cita[] buscarPorEspecialidad(String especialidad) {
        Cita[] resultado = new Cita[count];
        int idx = 0;

        for (int i = 0; i < count; i++) {
            Cita c = citas[i];
            if (c != null && c.getMedico().getEspecialidad().equalsIgnoreCase(especialidad)) {
                resultado[idx++] = c;
            }
        }

        return resultado;
    }

    public Cita[] buscarPorMedicoYFecha(Medico medico, String fecha) {
        Cita[] resultado = new Cita[count];
        int idx = 0;

        for (int i = 0; i < count; i++) {
            Cita c = citas[i];
            if (c != null && c.getMedico().equals(medico) && c.getFechaHora().startsWith(fecha)) {
                resultado[idx++] = c;
            }
        }

        return resultado;
    }

    public boolean programarCita(String fechaHora, String modalidad, Paciente paciente, Medico medico, Consultorio consultorio) {
        if (paciente == null || medico == null || consultorio == null) {
            return false;
        }

        if (!validarDisponibilidad(medico, consultorio, fechaHora)) {
            return false;
        }

        if (!consultorio.getEstado().equalsIgnoreCase("Disponible")) {
            return false;
        }

        Cita cita = new Cita(fechaHora, modalidad, paciente, medico, consultorio);
        return agregarCita(cita);
    }
}
