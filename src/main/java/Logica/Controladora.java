/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.util.ArrayList;
import java.util.List;
import persistencia.ControladoraPersistencia;
import Logica.Usuario;
import java.util.Base64;
/**
 *
 * @author agude
 */
public class Controladora {

    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
    
    public List<Usuario> getUsuario() {
        return controlPersis.getUsuario();
    }

    

    
    public void borrarUsuario(int id){
    controlPersis.borrarUsuario(id);
    }
    
    public void editarUsuario(Usuario usu) {
        controlPersis.editarUsuario(usu);
    }
 
    public Usuario traerUsuario(int id) {
        return controlPersis.traerUsuario(id); 
    }

    public List<Abogado> getAbogado() {
        return controlPersis.getAbogado();
    }

    public List<Casos> getCasos() {
        return controlPersis.getCasos();
    }

    public List<Cliente> getClientes() {
        return controlPersis.getClientes();
    }

    public Abogado traerAbogado(int idAboga) {
        return controlPersis.traerAbogado(idAboga);
    }

    public Cliente traerCliente(int idClien) {
        return controlPersis.traerCliente(idClien);  
    }

    public void crearAbogado(String dni, String nombre, String apellidos, String telefono, String direccion, String especialidad, Usuario usuario) {
        Abogado abo = new Abogado();
        abo.setDni(dni);
        abo.setNombre(nombre);
        abo.setApellidos(apellidos);
        abo.setTelefono(telefono);
        abo.setDireccion(direccion);
        abo.setEspecialidad(especialidad);
        abo.setUnUsuario(usuario);
        
        controlPersis.crearAbogado(abo);
    }

    public void crearCaso(Casos cas) {
        controlPersis.crearCaso(cas);
    }

    public void crearCliente(String dni, String nombre, String apellidos, String telefono, String direccion, String fechanac) {
        Cliente cli = new Cliente();
        cli.setDni(dni);
        cli.setNombre(nombre);
        cli.setApellidos(apellidos);
        cli.setTelefono(telefono);
        cli.setDireccion(direccion);
        cli.setFecha_nac(fechanac);
        
        controlPersis.crearCliente(cli);
    }

    public void borrarAbogado(int id) {
        controlPersis.borrarAbogado(id);
    }

    public void editarAbogado(Abogado abo) {
        controlPersis.editarAbogado(abo);
    }

    public Casos traerCasos(int id) {
       return controlPersis.traerCasos(id);
    }

    public void editarCasos(Casos cas) {
        controlPersis.editarCasos(cas);
    }

    public void borrarCasos(int id) {
        controlPersis.borrarCasos(id);
    }
    
    public void borrarClientes(int id) {
        controlPersis.borrarClientes(id);
    }
    
    public void editarCliente(Cliente cli) {
        controlPersis.editarCliente(cli);
    }
    
    private String desencriptarpassword(String contrasenia_encript) {
        byte[] arregloByteDecodificado = Base64.getDecoder().decode(contrasenia_encript);
        String textoDecodificado = new String(arregloByteDecodificado);
        return textoDecodificado;
    }
    
    public int comprobarId(String usuarios, String contrasenia_encript) {
        List<Usuario> listaUsuario = new ArrayList<Usuario>();
       listaUsuario = controlPersis.getUsuario();
        for (Usuario usu:listaUsuario) {
            if (usu.getUsuarios().equals(usuarios)) {
                if (desencriptarpassword(usu.getContrasenia()).equals(contrasenia_encript)) {
                    return usu.getId_usuario();
                }
            }
        }
        return 0;
    }
    public boolean comprobarAcceso(String usuarios, String contrasenia) {
       List<Usuario> listaUsuario = new ArrayList<Usuario>();
       listaUsuario = controlPersis.getUsuario();
        for (Usuario usu:listaUsuario) {
            if (usu.getUsuarios().equals(usuarios)) {
                if (desencriptarpassword(usu.getContrasenia()).equals(contrasenia)) {
                    return true;
                }
            }
        }
        return false;
    }
    public String comprobarRol(String usuarios, String contrasenia) {
       List<Usuario> listaUsuario = new ArrayList<Usuario>();
       listaUsuario = controlPersis.getUsuario();
        for (Usuario usu:listaUsuario) {
            if (usu.getUsuarios().equals(usuarios)) {
                if (desencriptarpassword(usu.getContrasenia()).equals(contrasenia)) {
                    return usu.getRol();
                }
            }
        }
        return "";
    }

    public void crearUsuario(String usuarios, String contrasenia, String rol) {
        Usuario usu = new Usuario();
        usu.setUsuarios(usuarios);
        usu.setContrasenia(contrasenia);
        usu.setRol(rol);
        controlPersis.crearUsuario(usu);
    }

    public List<Casos> miCaso(int idUsu) {
        List<Casos> listaCasos = new ArrayList<Casos>();
        List<Casos> listaAllCasos = controlPersis.getCasos();
        for (Casos cas:listaAllCasos) {
            if (cas.getUnUsuario().getId_usuario()== idUsu ) {
                    listaCasos.add(cas);
            }
        }
        return listaCasos;
    }

    public void historialCasos(String categoria_caso, String fecha, String tipo_solicitud, String observaciones, String comentarios, String descripcion, Abogado abogado, Cliente cliente, Usuario usu) {
        LogCasos Logcas = new LogCasos();
        Logcas.setFecha(fecha);
        Logcas.setTipo_solicitud(tipo_solicitud);
        Logcas.setCategoria_caso(categoria_caso);
        Logcas.setComentarios(comentarios);
        Logcas.setObservaciones(observaciones);
        Logcas.setDescripcion(descripcion);
        Logcas.setClien(cliente);
        Logcas.setAboga(abogado);
        Logcas.setUnUsuario(usu);
        
        controlPersis.historialCasos(Logcas);
    }

    public List<LogCasos> getLogCasos() {
       return controlPersis.getLogCasos();
    }
    
    public List<Casos> listaCasosHoy(int idUsu, String fActual){
        return controlPersis.listaCasosHoy(idUsu,fActual);
    }

    public Datos traerDatos(int id) {
        return controlPersis.traerDatos(id);
    }
       
}
