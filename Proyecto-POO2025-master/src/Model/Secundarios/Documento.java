/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Secundarios;

import java.time.LocalDateTime;

/**
 *
 * @author leonardorodriguez
 */
public class Documento {
     private static int contadorId = 1;

    private int idDocumento;
    private String tipo;          // Ej: "Informe", "Resultado", "Receta digital", etc.
    private String descripcion;   // Breve descripción
    private LocalDateTime fecha;
    private String rutaArchivo;   // Ruta en disco si fuera necesario (opcional)

    // Opcional: asociar a una consulta u orden específica
    private Consulta consulta;
    private Orden orden;

    public Documento(String tipo, String descripcion) {
        this.idDocumento = contadorId++;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = LocalDateTime.now();
    }

    public int getIdDocumento() {
        return idDocumento;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }

    public Orden getOrden() {
        return orden;
    }

    public void setOrden(Orden orden) {
        this.orden = orden;
    }

    @Override
    public String toString() {
        return "Documento #" + idDocumento +
               " Tipo: " + tipo +
               " Fecha: " + fecha +
               " Descripción: " + descripcion;
    }
}
