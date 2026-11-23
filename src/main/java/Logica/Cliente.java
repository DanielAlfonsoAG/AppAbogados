/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

/**
 *
 * @author Dani
 */
@Entity
public class Cliente extends Persona implements Serializable {

   private String fecha_nac;
   @OneToMany(mappedBy = "clien")
    private List<Casos> listaCasos;

    public Cliente() {
    }

    public Cliente(String fecha_nac, List<Casos> listaCasos, int id, String dni, String nombre, String apellidos, String telefono, String direccion) {
        super(id, dni, nombre, apellidos, telefono, direccion);
        this.fecha_nac = fecha_nac;
        this.listaCasos = listaCasos;
    }

    public String getFecha_nac() {
        return fecha_nac;
    }

    public List<Casos> getListaCasos() {
        return listaCasos;
    }

    public void setFecha_nac(String fecha_nac) {
        this.fecha_nac = fecha_nac;
    }

    public void setListaCasos(List<Casos> listaCasos) {
        this.listaCasos = listaCasos;
    }
   
}
