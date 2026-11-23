/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import Logica.Casos;
import Logica.Cliente;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import persistencia.exceptions.NonexistentEntityException;

/**
 *
 * @author Dani
 */
public class ClienteJpaController implements Serializable {

    public ClienteJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
    public ClienteJpaController(){
            emf = Persistence.createEntityManagerFactory("valbuenaAbogadosPU");
    }
    public void create(Cliente cliente) {
        if (cliente.getListaCasos() == null) {
            cliente.setListaCasos(new ArrayList<Casos>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            List<Casos> attachedListaCasos = new ArrayList<Casos>();
            for (Casos listaCasosCasosToAttach : cliente.getListaCasos()) {
                listaCasosCasosToAttach = em.getReference(listaCasosCasosToAttach.getClass(), listaCasosCasosToAttach.getId_casos());
                attachedListaCasos.add(listaCasosCasosToAttach);
            }
            cliente.setListaCasos(attachedListaCasos);
            em.persist(cliente);
            for (Casos listaCasosCasos : cliente.getListaCasos()) {
                Cliente oldClienOfListaCasosCasos = listaCasosCasos.getClien();
                listaCasosCasos.setClien(cliente);
                listaCasosCasos = em.merge(listaCasosCasos);
                if (oldClienOfListaCasosCasos != null) {
                    oldClienOfListaCasosCasos.getListaCasos().remove(listaCasosCasos);
                    oldClienOfListaCasosCasos = em.merge(oldClienOfListaCasosCasos);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Cliente cliente) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Cliente persistentCliente = em.find(Cliente.class, cliente.getId());
            List<Casos> listaCasosOld = persistentCliente.getListaCasos();
            List<Casos> listaCasosNew = cliente.getListaCasos();
            List<Casos> attachedListaCasosNew = new ArrayList<Casos>();
            for (Casos listaCasosNewCasosToAttach : listaCasosNew) {
                listaCasosNewCasosToAttach = em.getReference(listaCasosNewCasosToAttach.getClass(), listaCasosNewCasosToAttach.getId_casos());
                attachedListaCasosNew.add(listaCasosNewCasosToAttach);
            }
            listaCasosNew = attachedListaCasosNew;
            cliente.setListaCasos(listaCasosNew);
            cliente = em.merge(cliente);
            for (Casos listaCasosOldCasos : listaCasosOld) {
                if (!listaCasosNew.contains(listaCasosOldCasos)) {
                    listaCasosOldCasos.setClien(null);
                    listaCasosOldCasos = em.merge(listaCasosOldCasos);
                }
            }
            for (Casos listaCasosNewCasos : listaCasosNew) {
                if (!listaCasosOld.contains(listaCasosNewCasos)) {
                    Cliente oldClienOfListaCasosNewCasos = listaCasosNewCasos.getClien();
                    listaCasosNewCasos.setClien(cliente);
                    listaCasosNewCasos = em.merge(listaCasosNewCasos);
                    if (oldClienOfListaCasosNewCasos != null && !oldClienOfListaCasosNewCasos.equals(cliente)) {
                        oldClienOfListaCasosNewCasos.getListaCasos().remove(listaCasosNewCasos);
                        oldClienOfListaCasosNewCasos = em.merge(oldClienOfListaCasosNewCasos);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = cliente.getId();
                if (findCliente(id) == null) {
                    throw new NonexistentEntityException("The cliente with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(int id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Cliente cliente;
            try {
                cliente = em.getReference(Cliente.class, id);
                cliente.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The cliente with id " + id + " no longer exists.", enfe);
            }
            List<Casos> listaCasos = cliente.getListaCasos();
            for (Casos listaCasosCasos : listaCasos) {
                listaCasosCasos.setClien(null);
                listaCasosCasos = em.merge(listaCasosCasos);
            }
            em.remove(cliente);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Cliente> findClienteEntities() {
        return findClienteEntities(true, -1, -1);
    }

    public List<Cliente> findClienteEntities(int maxResults, int firstResult) {
        return findClienteEntities(false, maxResults, firstResult);
    }

    private List<Cliente> findClienteEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Cliente.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Cliente findCliente(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Cliente.class, id);
        } finally {
            em.close();
        }
    }

    public int getClienteCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Cliente> rt = cq.from(Cliente.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
