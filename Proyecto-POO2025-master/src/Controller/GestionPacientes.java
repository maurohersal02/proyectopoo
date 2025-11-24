/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Secundarios.Paciente;

/**
 *
 * @author Alvaro
 */
public class GestionPacientes {
    private int cantidad;
    private  Paciente[] pacientes;
    private int count;
            
     public GestionPacientes () {
        pacientes = new Paciente[200];
        count = 0;
    }


    public boolean agregarPaciente(Paciente p) {
        if (count < pacientes.length) {
            pacientes[count++] = p;
            return true;
        }
        return false;
    }

    public Paciente buscarPorDni(String dni) {
        for (int i = 0; i < count; i++) {
            if (pacientes[i].getDni().equals(dni)) {
                return pacientes[i];
            }
        }
        return null;
    }

    public Paciente[] buscarPorNombre(String nombre) {
        Paciente[] resultado = new Paciente[count];
        int idx = 0;

        for (int i = 0; i < count; i++) {
            Paciente p = pacientes[i];

            if (p.getNombres().toLowerCase().contains(nombre.toLowerCase()) ||
                p.getApellidos().toLowerCase().contains(nombre.toLowerCase())) {

                resultado[idx++] = p;
            }
        }

        return resultado;
    }


    public boolean actualizarPaciente(String dni, Paciente actualizado) {
        for (int i = 0; i < count; i++) {
            if (pacientes[i].getDni().equals(dni)) {

                pacientes[i] = actualizado; 
                return true;
            }
        }
        return false;
    }

    public boolean eliminarPaciente(String dni) {

        for (int i = 0; i < count; i++) {

            if (pacientes[i].getDni().equals(dni)) {

                // Mover los demás hacia arriba
                for (int j = i; j < count - 1; j++) {
                    pacientes[j] = pacientes[j + 1];
                }

                pacientes[count - 1] = null;
                count--;

                return true;
            }
        }
        return false;
    }

    public Paciente[] listarPacientes() {
        return pacientes;
    }
}
