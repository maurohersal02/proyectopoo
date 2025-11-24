/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Secundarios.Consultorio;
import Model.Secundarios.Horario;

/**
 *
 * @author Alvaro
 */
 public class GestionConsultorio {
     private Consultorio[] consultorios;
    private int count;
    private Horario[] horarios;
    private int countHorarios;

    public GestionConsultorio() {
        consultorios = new Consultorio[100];
        count = 0;
        horarios = new Horario[200];
        countHorarios = 0;
    }

    public boolean registrarConsultorio(Consultorio c) {
        if (count < consultorios.length) {
            consultorios[count++] = c;
            return true;
        }
        return false;
    }


    public Consultorio buscarPorCodigo(String codigo) {
        for (int i = 0; i < count; i++) {
            if (consultorios[i].getCodigo().equals(codigo)) {
                return consultorios[i];
            }
        }
        return null;
    }


    public Consultorio[] buscarPorEspecialidad(String especialidad) {

        Consultorio[] resultado = new Consultorio[count];
        int idx = 0;

        for (int i = 0; i < count; i++) {
            Consultorio c = consultorios[i];

            if (c.getEspecialidad().equalsIgnoreCase(especialidad)) {
                resultado[idx++] = c;
            }
        }

        return resultado;
    }


    public Consultorio[] buscarPorEstado(String estado) {
        Consultorio[] resultado = new Consultorio[count];
        int idx = 0;

        for (int i = 0; i < count; i++) {
            Consultorio c = consultorios[i];

            if (c.getEstado().equalsIgnoreCase(estado)) {
                resultado[idx++] = c;
            }
        }

        return resultado;
    }


    public boolean estaDisponible(String codigo) {
        Consultorio c = buscarPorCodigo(codigo);
        return c != null && c.getEstado().equalsIgnoreCase("Disponible");
    }


    public boolean actualizarConsultorio(String codigo, Consultorio actualizado) {
        for (int i = 0; i < count; i++) {
            if (consultorios[i].getCodigo().equals(codigo)) {
                consultorios[i] = actualizado;
                return true;
            }
        }
        return false;
    }


    public boolean eliminarConsultorio(String codigo) {
        for (int i = 0; i < count; i++) {
            if (consultorios[i].getCodigo().equals(codigo)) {

                // mover los elementos hacia arriba
                for (int j = i; j < count - 1; j++) {
                    consultorios[j] = consultorios[j + 1];
                }

                consultorios[count - 1] = null;
                count--;

                return true;
            }
        }
        return false;
    }


    public Consultorio[] listarConsultorios() {
        return consultorios;
    }

    // ====== HORARIOS ======

    public boolean registrarHorario(Horario horario) {
        if (horario == null) {
            return false;
        }
        if (countHorarios < horarios.length) {
            horarios[countHorarios++] = horario;
            return true;
        }
        return false;
    }

    public Horario[] listarHorarios() {
        return horarios;
    }

    public Horario[] buscarHorariosPorMedico(String medicoId) {
        Horario[] resultado = new Horario[countHorarios];
        int idx = 0;

        for (int i = 0; i < countHorarios; i++) {
            Horario h = horarios[i];
            if (h != null && h.getMedicoID().equalsIgnoreCase(medicoId)) {
                resultado[idx++] = h;
            }
        }

        return resultado;
    }

    public boolean estaDisponibleEnHorario(String codigo, String fecha, String hora) {
        Consultorio c = buscarPorCodigo(codigo);
        if (c == null || !c.getEstado().equalsIgnoreCase("Disponible")) {
            return false;
        }

        boolean tieneHorario = false;

        for (int i = 0; i < countHorarios; i++) {
            Horario h = horarios[i];
            if (h != null && h.getConsultorio().equalsIgnoreCase(codigo) &&
                h.getFecha().equals(fecha)) {
                tieneHorario = true;
                if (hora.compareTo(h.getHoraInicio()) >= 0 && hora.compareTo(h.getHoraFin()) <= 0) {
                    return true;
                }
            }
        }

        // Si no hay un horario definido para esa fecha, se considera disponible
        return !tieneHorario;
    }
}

