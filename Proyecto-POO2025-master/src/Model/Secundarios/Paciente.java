/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Secundarios;

/**
 *
 * @author Alvaro
 */
public class Paciente {
    private String dni, Nombres, Apellidos, fechaNacimiento, Sexo, telefono, direccion, contactoEmergancia; 

    public Paciente(String dni, String Nombres, String Apellidos, String fechaNacimiento, String Sexo, String telefono, String direccion, String contactoEmergancia) {
        this.dni = dni;
        this.Nombres = Nombres;
        this.Apellidos = Apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.Sexo = Sexo;
        this.telefono = telefono;
        this.direccion = direccion;
        this.contactoEmergancia = contactoEmergancia;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return Nombres;
    }

    public void setNombres(String Nombres) {
        this.Nombres = Nombres;
    }

    public String getApellidos() {
        return Apellidos;
    }

    public void setApellidos(String Apellidos) {
        this.Apellidos = Apellidos;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSexo() {
        return Sexo;
    }

    public void setSexo(String Sexo) {
        this.Sexo = Sexo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getContactoEmergancia() {
        return contactoEmergancia;
    }

    public void setContactoEmergancia(String contactoEmergancia) {
        this.contactoEmergancia = contactoEmergancia;
    }
    
}
