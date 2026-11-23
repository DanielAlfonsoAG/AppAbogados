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
import Logica.Abogado;
import Logica.Casos;
import Logica.Cliente;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import persistencia.exceptions.NonexistentEntityException;

/**
 *
 * @author Dani
 */
public class CasosJpaController implements Serializable {

    public CasosJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
    public CasosJpaController(){
            emf = Persistence.createEntityManagerFactory("valbuenaAbogadosPU");
    }
    public void create(Casos casos) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Abogado aboga = casos.getAboga();
            if (aboga != null) {
                aboga = em.getReference(aboga.getClass(), aboga.getId());
                casos.setAboga(aboga);
            }
            Cliente clien = casos.getClien();
            if (clien != null) {
                clien = em.getReference(clien.getClass(), clien.getId());
                casos.setClien(clien);
            }
            em.persist(casos);
            if (aboga != null) {
                aboga.getListaCasos().add(casos);
                aboga = em.merge(aboga);
            }
            if (clien != null) {
                clien.getListaCasos().add(casos);
                clien = em.merge(clien);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Casos casos) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Casos persistentCasos = em.find(Casos.class, casos.getId_casos());
            Abogado abogaOld = persistentCasos.getAboga();
            Abogado abogaNew = casos.getAboga();
            Cliente clienOld = persistentCasos.getClien();
            Cliente clienNew = casos.getClien();
            if (abogaNew != null) {
                abogaNew = em.getReference(abogaNew.getClass(), abogaNew.getId());
                casos.setAboga(abogaNew);
            }
            if (clienNew != null) {
                clienNew = em.getReference(clienNew.getClass(), clienNew.getId());
                casos.setClien(clienNew);
            }
            casos = em.merge(casos);
            if (abogaOld != null && !abogaOld.equals(abogaNew)) {
                abogaOld.getListaCasos().remove(casos);
                abogaOld = em.merge(abogaOld);
            }
            if (abogaNew != null && !abogaNew.equals(abogaOld)) {
                abogaNew.getListaCasos().add(casos);
                abogaNew = em.merge(abogaNew);
            }
            if (clienOld != null && !clienOld.equals(clienNew)) {
                clienOld.getListaCasos().remove(casos);
                clienOld = em.merge(clienOld);
            }
            if (clienNew != null && !clienNew.equals(clienOld)) {
                clienNew.getListaCasos().add(casos);
                clienNew = em.merge(clienNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = casos.getId_casos();
                if (findCasos(id) == null) {
                    throw new NonexistentEntityException("The casos with id " + id + " no longer exists.");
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
            Casos casos;
            try {
                casos = em.getReference(Casos.class, id);
                casos.getId_casos();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The casos with id " + id + " no longer exists.", enfe);
            }
            Abogado aboga = casos.getAboga();
            if (aboga != null) {
                aboga.getListaCasos().remove(casos);
                aboga = em.merge(aboga);
            }
            Cliente clien = casos.getClien();
            if (clien != null) {
                clien.getListaCasos().remove(casos);
                clien = em.merge(clien);
            }
            em.remove(casos);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Casos> findCasosEntities() {
        return findCasosEntities(true, -1, -1);
    }

    public List<Casos> findCasosEntities(int maxResults, int firstResult) {
        return findCasosEntities(false, maxResults, firstResult);
    }

    private List<Casos> findCasosEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Casos.class));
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

    public Casos findCasos(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Casos.class, id);
        } finally {
            em.close();
        }
    }

    public int getCasosCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Casos> rt = cq.from(Casos.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
