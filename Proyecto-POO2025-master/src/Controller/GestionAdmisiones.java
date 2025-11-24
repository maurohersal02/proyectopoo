package Controller;

import Model.Secundarios.Cita;
import Model.Secundarios.Consulta;
import Model.Secundarios.Orden;
import Model.Secundarios.Consultorio;

public class GestionAdmisiones {

    public boolean checkIn(Cita cita, String dniPaciente) {
        if (cita == null || cita.getPaciente() == null) {
            return false;
        }

        if (!cita.getPaciente().getDni().equals(dniPaciente)) {
            return false;
        }

        if (!(cita.getEstado().equals("Programada") || cita.getEstado().equals("Confirmada"))) {
            return false;
        }

        Consultorio consultorio = cita.getConsultorio();
        if (consultorio == null || !consultorio.getEstado().equalsIgnoreCase("Disponible")) {
            return false;
        }

        cita.marcarEnSala();
        consultorio.marcarOcupado();
        return true;
    }

    public boolean checkOut(Cita cita, Consulta consulta) {
        if (cita == null || consulta == null) {
            return false;
        }

        if (!consulta.getEstado().equals("Cerrada")) {
            return false;
        }

        Orden[] ordenes = consulta.getOrdenes();
        if (ordenes != null) {
            for (Orden o : ordenes) {
                if (o != null && !o.getEstado().equals("Entregada")) {
                    return false;
                }
            }
        }

        cita.marcarAtendida();
        Consultorio consultorio = cita.getConsultorio();
        if (consultorio != null) {
            consultorio.marcarDisponible();
        }
        return true;
    }
}
