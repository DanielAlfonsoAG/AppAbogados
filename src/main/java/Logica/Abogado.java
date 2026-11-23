/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Entity;

import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;


@Entity
public class Abogado extends Persona implements Serializable{

    private String especialidad;
    
    @OneToMany(mappedBy = "Aboga")
    private List<Casos> listaCasos;
    
    @OneToOne
    private Usuario unUsuario;

    public Abogado() {
    }

    public Abogado(String especialidad, List<Casos> listaCasos, Usuario unUsuario, int id, String dni, String nombre, String apellidos, String telefono, String direccion) {
        super(id, dni, nombre, apellidos, telefono, direccion);
        this.especialidad = especialidad;
        this.listaCasos = listaCasos;
        this.unUsuario = unUsuario;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public List<Casos> getListaCasos() {
        return listaCasos;
    }

    public Usuario getUnUsuario() {
        return unUsuario;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setListaCasos(List<Casos> listaCasos) {
        this.listaCasos = listaCasos;
    }

    public void setUnUsuario(Usuario unUsuario) {
        this.unUsuario = unUsuario;
    }
}
