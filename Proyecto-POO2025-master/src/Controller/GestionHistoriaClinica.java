package Controller;

import Model.Secundarios.Consulta;
import Model.Secundarios.Documento;
import Model.Secundarios.HistoriaClinica;
import Model.Secundarios.Orden;
import Model.Secundarios.Paciente;

public class GestionHistoriaClinica {
    private HistoriaClinica[] historias;
    private int count;

    public GestionHistoriaClinica() {
        this.historias = new HistoriaClinica[200];
        this.count = 0;
    }

    public HistoriaClinica obtenerHistoria(Paciente paciente) {
        if (paciente == null) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            HistoriaClinica h = historias[i];
            if (h != null && h.getPaciente().getDni().equals(paciente.getDni())) {
                return h;
            }
        }

        if (count < historias.length) {
            HistoriaClinica nueva = new HistoriaClinica(paciente);
            historias[count++] = nueva;
            return nueva;
        }
        return null;
    }

    public void registrarConsulta(Consulta consulta) {
        if (consulta == null) {
            return;
        }
        HistoriaClinica historia = obtenerHistoria(consulta.getPaciente());
        if (historia != null) {
            historia.agregarConsulta(consulta);
        }
    }

    public void registrarOrden(Orden orden) {
        if (orden == null) {
            return;
        }
        HistoriaClinica historia = obtenerHistoria(orden.getPaciente());
        if (historia != null) {
            historia.agregarOrden(orden);
        }
    }

    public void registrarDocumento(Paciente paciente, Documento documento) {
        HistoriaClinica historia = obtenerHistoria(paciente);
        if (historia != null) {
            historia.agregarDocumento(documento);
        }
    }

    public HistoriaClinica[] listarHistorias() {
        return historias;
    }
}
