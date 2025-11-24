package Controller;

import Model.Secundarios.Consulta;
import Model.Secundarios.Orden;
import Model.Secundarios.Paciente;
import Controller.GestionHistoriaClinica;

public class GestionOrdenes {
    private Orden[] ordenes;
    private int count;

    public GestionOrdenes() {
        this.ordenes = new Orden[300];
        this.count = 0;
    }

    public Orden crearOrden(String tipo, String detalle, double precio, Consulta consulta) {
        if (consulta == null) {
            return null;
        }

        Orden nueva = new Orden(tipo, detalle, consulta, precio);
        if (count < ordenes.length) {
            ordenes[count++] = nueva;
            consulta.agregarOrden(nueva);
            return nueva;
        }
        return null;
    }

    public Orden crearOrden(String tipo, String detalle, double precio, Consulta consulta, GestionHistoriaClinica gestionHistoria) {
        Orden nueva = crearOrden(tipo, detalle, precio, consulta);
        if (nueva != null && gestionHistoria != null) {
            gestionHistoria.registrarOrden(nueva);
        }
        return nueva;
    }

    public Orden buscarPorId(int id) {
        for (int i = 0; i < count; i++) {
            if (ordenes[i] != null && ordenes[i].getIdOrden() == id) {
                return ordenes[i];
            }
        }
        return null;
    }

    public boolean registrarTomaMuestra(int idOrden) {
        Orden o = buscarPorId(idOrden);
        if (o != null) {
            o.registrarTomaMuestra();
            return true;
        }
        return false;
    }

    public boolean registrarResultado(int idOrden, String resultado, String archivo) {
        Orden o = buscarPorId(idOrden);
        if (o != null) {
            o.registrarResultado(resultado, archivo);
            return true;
        }
        return false;
    }

    public boolean marcarEntregada(int idOrden) {
        Orden o = buscarPorId(idOrden);
        if (o != null) {
            o.marcarEntregada();
            return true;
        }
        return false;
    }

    public Orden[] buscarPorEstado(String estado) {
        Orden[] resultado = new Orden[count];
        int idx = 0;

        for (int i = 0; i < count; i++) {
            Orden o = ordenes[i];
            if (o != null && o.getEstado().equalsIgnoreCase(estado)) {
                resultado[idx++] = o;
            }
        }
        return resultado;
    }

    public Orden[] buscarPorPaciente(Paciente paciente) {
        Orden[] resultado = new Orden[count];
        int idx = 0;

        if (paciente == null) {
            return resultado;
        }

        for (int i = 0; i < count; i++) {
            Orden o = ordenes[i];
            if (o != null && o.getPaciente() != null && o.getPaciente().getDni().equals(paciente.getDni())) {
                resultado[idx++] = o;
            }
        }
        return resultado;
    }

    public Orden[] listarOrdenes() {
        return ordenes;
    }
}
