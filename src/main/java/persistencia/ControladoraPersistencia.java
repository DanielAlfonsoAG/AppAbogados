/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import Logica.Abogado;
import Logica.Casos;
import Logica.Cliente;
import Logica.Datos;
import Logica.LogCasos;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import Logica.Usuario;
import java.util.Base64;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import persistencia.exceptions.NonexistentEntityException;

/**
 *
 * @author agude
 */
public class ControladoraPersistencia {

    UsuarioJpaController usuJPA = new UsuarioJpaController();
    AbogadoJpaController aboJPA = new AbogadoJpaController();
    CasosJpaController casJPA = new CasosJpaController();
    ClienteJpaController cliJPA = new ClienteJpaController();
    PersonaJpaController perJPA = new PersonaJpaController();
    LogCasosJpaController LogCasJPA = new LogCasosJpaController();
    DatosJpaController datJPA = new DatosJpaController();

    public List<Usuario> getUsuario() {
        return usuJPA.findUsuarioEntities();
    }
    public List<Abogado> getAbogado() {
        return aboJPA.findAbogadoEntities();
    }

    public List<Casos> getCasos() {
        return casJPA.findCasosEntities();
    }

    public List<Cliente> getClientes() {
        return cliJPA.findClienteEntities();
    }
    
    public void crearUsuario(Usuario usu) {
        Usuario usuarioExistente = findUsuarios(usu.getUsuarios());
        
        if (usuarioExistente == null) {
            String tmp = encriptarpassword(usu.getContrasenia());
            usu.setContrasenia(tmp);

            usuJPA.create(usu);
        
    }
        // Si el usuario ya existe, no lo creamos
        System.out.println("El usuario con el nombre '" + usu.getUsuarios() + "' ya existe."); 
    }
    
    public Usuario findUsuarios (String usuarios) {
         EntityManager em = usuJPA.getEntityManager();
        // Consulta para encontrar un usuario por nombre
        Query query = em.createQuery("SELECT u FROM Usuario u WHERE u.usuarios = :usuarios");
        query.setParameter("usuarios", usuarios);

        try {
            return (Usuario) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } 
    }
    
    public void editarUsuario(Usuario usu) {
        try {
            String tmp = encriptarpassword(usu.getContrasenia());
        usu.setContrasenia(tmp);
            usuJPA.edit(usu);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex );
        }
    }
    public void borrarUsuario(int id) {
        try {
            usuJPA.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex );
        }
    }     
    
    public Usuario traerUsuario(int id) {
        Usuario usuEnviar= usuJPA.findUsuario(id);
        String tmp = desencriptarpassword(usuEnviar.getContrasenia());
        usuEnviar.setContrasenia(tmp);
        return usuEnviar;
    }

    public Abogado traerAbogado(int idAboga) {
        return aboJPA.findAbogado(idAboga);
    }

    public Cliente traerCliente(int idClien) {
        return cliJPA.findCliente(idClien);
    }

    public void crearAbogado(Abogado abo) {
        aboJPA.create(abo);
    }

    public void crearCliente(Cliente cli) {
        cliJPA.create(cli);
    }

    public void crearCaso(Casos cas) {
        casJPA.create(cas);
    }

    public void borrarAbogado(int id) {
        try {
            aboJPA.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void editarAbogado(Abogado abo) {
        try {
            aboJPA.edit(abo);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Casos traerCasos(int id) {
        return casJPA.findCasos(id);
    }

    public void editarCasos(Casos cas) {
        try {
            casJPA.edit(cas);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void borrarCasos(int id) {
        try {
            casJPA.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private String encriptarpassword(String contrasenia) {
        String codigo = Base64.getEncoder().encodeToString(contrasenia.getBytes());
       return codigo;
    }

    private String desencriptarpassword(String contrasenia) {
        byte[] arregloByteDecodificado = Base64.getDecoder().decode(contrasenia);
        String textoDecodificado = new String(arregloByteDecodificado);
        return textoDecodificado;
    }

    public void borrarClientes(int id) {
        try {
            cliJPA.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void editarCliente(Cliente cli) {
        try {
            cliJPA.edit(cli);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void historialCasos(LogCasos Logcas) {
        LogCasJPA.create(Logcas);
    }

    public List<LogCasos> getLogCasos() {
        return LogCasJPA.findLogCasosEntities();
    }
    
    public List<Casos> listaCasosHoy(int idUsu, String fActual){
        EntityManager em = casJPA.getEntityManager();
        String fechaBuscar = fActual.substring(0, 10); // Obtiene solo la fecha en formato "yyyy-MM-dd"
        
        Query query = em.createQuery("SELECT c FROM Casos c WHERE c.fecha LIKE :fechaBuscar AND c.unUsuario.id_usuario = :idUsu ORDER BY c.fecha");
        query.setParameter("fechaBuscar", fechaBuscar + "%");
        query.setParameter("idUsu", idUsu);
        
        List<Casos> lista= query.getResultList();
        return lista;
    }

    public Datos traerDatos(int id) {
        return datJPA.findDatos(id);
    }
    
}