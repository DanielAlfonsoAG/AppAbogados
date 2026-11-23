/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

/**
 *
 * @author Dani
 */
@Entity
public class Casos implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private int id_casos;
    private String categoria_caso;
    private String fecha;
    private String tipo_solicitud;
    private String descripcion;
    private String observaciones;
    private String comentarios;
    private String archivos;
    private String estado;
    
    @ManyToOne
    @JoinColumn(name="id_aboga")
    private Abogado aboga;
    
    @ManyToOne
    @JoinColumn(name="id_client")
    private Cliente clien;
    
    @OneToOne
    private Usuario unUsuario;

    public Casos() {
    }

    public Casos(int id_casos, String categoria_caso, String fecha, String tipo_solicitud, String descripcion, String observaciones, String comentarios, String archivos, String estado, Abogado aboga, Cliente clien, Usuario unUsuario) {
        this.id_casos = id_casos;
        this.categoria_caso = categoria_caso;
        this.fecha = fecha;
        this.tipo_solicitud = tipo_solicitud;
        this.descripcion = descripcion;
        this.observaciones = observaciones;
        this.comentarios = comentarios;
        this.archivos = archivos;
        this.estado = estado;
        this.aboga = aboga;
        this.clien = clien;
        this.unUsuario = unUsuario;
    }

    public int getId_casos() {
        return id_casos;
    }

    public String getCategoria_caso() {
        return categoria_caso;
    }

    public String getFecha() {
        return fecha;
    }

    public String getTipo_solicitud() {
        return tipo_solicitud;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public String getComentarios() {
        return comentarios;
    }

    public String getArchivos() {
        return archivos;
    }

    public String getEstado() {
        return estado;
    }

    public Abogado getAboga() {
        return aboga;
    }

    public Cliente getClien() {
        return clien;
    }

    public Usuario getUnUsuario() {
        return unUsuario;
    }

    public void setId_casos(int id_casos) {
        this.id_casos = id_casos;
    }

    public void setCategoria_caso(String categoria_caso) {
        this.categoria_caso = categoria_caso;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setTipo_solicitud(String tipo_solicitud) {
        this.tipo_solicitud = tipo_solicitud;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    public void setArchivos(String archivos) {
        this.archivos = archivos;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setAboga(Abogado aboga) {
        this.aboga = aboga;
    }

    public void setClien(Cliente clien) {
        this.clien = clien;
    }

    public void setUnUsuario(Usuario unUsuario) {
        this.unUsuario = unUsuario;
    }

}
