/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Secundarios;

import Model.Medico;
import java.time.LocalDateTime;

/**
 *
 * @author Alvaro
 */
public class Orden {
    private static int contadorId = 1;

    private int idOrden;
    private String tipo;          // "Laboratorio", "Imagen", "Procedimiento"
    private String estado;        // "Pendiente", "En proceso", "Con resultado", "Entregada"
    private String detalle;       // descripción de la orden
    private String resultadoTexto;
    private String rutaArchivoResultado;
    private LocalDateTime fechaEmision;
    private LocalDateTime fechaResultado;

    private Consulta consulta;    // consulta asociada
    private Paciente paciente;    // paciente asociado (ayuda para búsquedas rápidas)
    private Medico medico;        // médico que solicitó la orden
    private double precio;

    // Constructor principal: al crear la orden, se marca como PENDIENTE
    public Orden(String tipo, String detalle, Consulta consulta) {
        this.idOrden = contadorId++;
        this.tipo = tipo;
        this.detalle = detalle;
        this.consulta = consulta;
        this.paciente = (consulta != null) ? consulta.getPaciente() : null;
        this.medico   = (consulta != null) ? consulta.getMedico() : null;

        this.estado = "Pendiente";
        this.fechaEmision = LocalDateTime.now();
        this.precio = 0;
    }

    public Orden(String tipo, String detalle, Consulta consulta, double precio) {
        this(tipo, detalle, consulta);
        this.precio = precio;
    }

    // Getters principales
    public int getIdOrden() {
        return idOrden;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstado() {
        return estado;
    }

    public String getDetalle() {
        return detalle;
    }

    public String getResultadoTexto() {
        return resultadoTexto;
    }

    public String getRutaArchivoResultado() {
        return rutaArchivoResultado;
    }

    public LocalDateTime getFechaEmision() {
        return fechaEmision;
    }

    public LocalDateTime getFechaResultado() {
        return fechaResultado;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public Medico getMedico() {
        return medico;
    }
    
    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // ===== CAMBIO DE ESTADOS =====

    /**
     * Registra la toma de muestra o realización del estudio.
     * Pasa de "Pendiente" a "En proceso".
     */
    public void registrarTomaMuestra() {
        if (estado.equals("Pendiente")) {
            this.estado = "En proceso";
        }
    }

    /**
     * Registra el resultado de la orden.
     * Pasa a "Con resultado" y guarda fecha y detalle.
     */
    public void registrarResultado(String resultadoTexto, String rutaArchivoResultado) {
        this.resultadoTexto = resultadoTexto;
        this.rutaArchivoResultado = rutaArchivoResultado;
        this.fechaResultado = LocalDateTime.now();
        this.estado = "Con resultado";
    }

    /**
     * Marca que el resultado ya fue entregado al paciente / médico.
     */
    public void marcarEntregada() {
        if (estado.equals("Con resultado")) {
            this.estado = "Entregada";
        }
    }

    @Override
    public String toString() {
        return "Orden #" + idOrden +
               " Tipo: " + tipo +
               " Estado: " + estado +
               " Paciente: " + (paciente != null ? paciente.getNombres() : "N/A") +
               " Medico: " + (medico != null ? medico.getNombres() : "N/A") +
               " Detalle: " + detalle;
    }
    
    
    
}
