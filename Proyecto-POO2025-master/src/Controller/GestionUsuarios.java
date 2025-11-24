package Controller;

import Model.Usuario;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template


/**
 *
 * @author Alvaro
 */
public class GestionUsuarios {
    private Usuario[] lista;
    private int nroEmpleados;

    public GestionUsuarios() {
        this.lista = new Usuario[100];
        this.nroEmpleados = 0;
    }
    
    public Usuario ValidarUsuario(String pUsuario, String pContraseña){
        for(int i = 0; i < nroEmpleados; i++){
            Usuario User = lista[i];
            if(User != null){
                if(User.getUsuario().equals(pUsuario) 
                        && User.getConstraseña().equals(pContraseña)){
                    return User;
                }
            }
        }
        return null;
    }
    
    public boolean cancelarUsuario(String Usuario) {

        for (int i = 0; i < nroEmpleados; i++) {
            if (lista[i].getUsuario().equals(Usuario)) {

                // Desplazar para eliminarlo
                for (int j = i; j < nroEmpleados - 1; j++) {
                    lista[j] = lista[j + 1];
                }

                lista[nroEmpleados - 1] = null;
                nroEmpleados--;
                return true;
            }
        }

        return false;
    }

    public boolean AgregarEmpleado(Usuario ref){
        if(nroEmpleados < lista.length){
            lista[nroEmpleados] = ref;
            nroEmpleados++;
            return true;
        }else{
            return false;
        }
    }
    
    public boolean EliminarEmpleado(String DNI){
        for(int i = 0; i < nroEmpleados; i++){
            if(lista[i].getEmpleado().getDNI().equals(DNI)){
                for(int j = i; j < nroEmpleados - 1; j++){
                    lista[j] = lista[j+1];
                }
                lista[nroEmpleados - 1] = null;
                nroEmpleados--;
                return true;
            }
        }
        return false;
    }
    
    public boolean EditarEmpleado(String DNI, Usuario nuevo){
        for(int i = 0; i < nroEmpleados; i++){
            if(lista[i].getEmpleado().getDNI().equals(DNI)){
                lista[i] = nuevo;
                return true;
            }
        }
        return false;
    }

    public Usuario[] getLista() {
        return lista;
    }

    public void agregarUsuario(Usuario u3) {
        if (u3 == null) {
            return;
        }

        for (int i = 0; i < nroEmpleados; i++) {
            if (lista[i].getUsuario().equalsIgnoreCase(u3.getUsuario())) {
                lista[i] = u3;
                return;
            }
        }

        if (nroEmpleados < lista.length) {
            lista[nroEmpleados] = u3;
            nroEmpleados++;
        }
    }

}
