package Controller;

import Model.Medico;
import Model.Secundarios.Consulta;
import Model.Secundarios.Consultorio;
import Model.Secundarios.Factura;

public class GestionReportes {

    public double calcularOcupacionConsultorios(GestionConsultorio gestionConsultorio) {
        if (gestionConsultorio == null) {
            return 0;
        }
        Consultorio[] consultorios = gestionConsultorio.listarConsultorios();
        int total = 0;
        int ocupados = 0;

        for (Consultorio c : consultorios) {
            if (c != null) {
                total++;
                if (c.getEstado().equalsIgnoreCase("Ocupado")) {
                    ocupados++;
                }
            }
        }
        if (total == 0) {
            return 0;
        }
        return (ocupados * 100.0) / total;
    }

    public double produccionPorMedico(GestionConsulta gestionConsulta, Medico medico) {
        if (gestionConsulta == null || medico == null) {
            return 0;
        }
        Consulta[] consultas = gestionConsulta.buscarConsultasPorMedico(medico);
        double total = 0;
        for (Consulta c : consultas) {
            if (c != null) {
                total += c.getPrecio();
            }
        }
        return total;
    }

    public double produccionPorEspecialidad(GestionConsulta gestionConsulta, String especialidad) {
        if (gestionConsulta == null) {
            return 0;
        }
        double total = 0;
        Consulta[] consultas = gestionConsulta.listarConsultas();
        for (Consulta c : consultas) {
            if (c != null && c.getMedico() != null && c.getMedico().getEspecialidad().equalsIgnoreCase(especialidad)) {
                total += c.getPrecio();
            }
        }
        return total;
    }

    public double ingresosTotales(GestionFactura gestionFactura) {
        if (gestionFactura == null) {
            return 0;
        }
        double total = 0;
        Factura[] facturas = gestionFactura.listarFacturas();
        for (Factura f : facturas) {
            if (f != null && f.getEstado() != null && !f.getEstado().equals("Anulada")) {
                total += f.getMontoTotal();
            }
        }
        return total;
    }
}
