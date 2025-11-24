/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Secundarios;

/**
 *
 * @author Alvaro
 */
public class HistoriaClinica {
    private Paciente paciente;

    private Consulta[] consultas;
    private int nroConsultas;

    private Orden[] ordenes;
    private int nroOrdenes;

    private Documento[] documentos;
    private int nroDocumentos;

    public HistoriaClinica(Paciente paciente) {
        this.paciente = paciente;
        this.consultas = new Consulta[100];   // tamaños fijos por simplicidad
        this.ordenes = new Orden[200];
        this.documentos = new Documento[200];
        this.nroConsultas = 0;
        this.nroOrdenes = 0;
        this.nroDocumentos = 0;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    // ========= CONSULTAS =========

    public void agregarConsulta(Consulta c) {
        if (c == null) return;
        if (nroConsultas < consultas.length) {
            consultas[nroConsultas] = c;
            nroConsultas++;
        } else {
            System.out.println("No se pueden registrar más consultas en la historia clínica.");
        }
    }

    public Consulta[] getConsultas() {
        // Devolvemos solo la parte útil del arreglo
        Consulta[] resultado = new Consulta[nroConsultas];
        for (int i = 0; i < nroConsultas; i++) {
            resultado[i] = consultas[i];
        }
        return resultado;
    }

    // ========= ÓRDENES =========

    public void agregarOrden(Orden o) {
        if (o == null) return;
        if (nroOrdenes < ordenes.length) {
            ordenes[nroOrdenes] = o;
            nroOrdenes++;
        } else {
            System.out.println("No se pueden registrar más órdenes en la historia clínica.");
        }
    }

    public Orden[] getOrdenes() {
        Orden[] resultado = new Orden[nroOrdenes];
        for (int i = 0; i < nroOrdenes; i++) {
            resultado[i] = ordenes[i];
        }
        return resultado;
    }

    // ========= DOCUMENTOS =========

    public void agregarDocumento(Documento d) {
        if (d == null) return;
        if (nroDocumentos < documentos.length) {
            documentos[nroDocumentos] = d;
            nroDocumentos++;
        } else {
            System.out.println("No se pueden registrar más documentos en la historia clínica.");
        }
    }

    public Documento[] getDocumentos() {
        Documento[] resultado = new Documento[nroDocumentos];
        for (int i = 0; i < nroDocumentos; i++) {
            resultado[i] = documentos[i];
        }
        return resultado;
    }

    @Override
    public String toString() {
        return "Historia clínica de: " + paciente.toString() +
               " | Consultas: " + nroConsultas +
               " | Órdenes: " + nroOrdenes +
               " | Documentos: " + nroDocumentos;
    }
}
