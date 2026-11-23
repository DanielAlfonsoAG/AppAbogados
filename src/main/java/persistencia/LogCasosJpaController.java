/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import Logica.LogCasos;
import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import persistencia.exceptions.NonexistentEntityException;

/**
 *
 * @author Dani
 */
public class LogCasosJpaController implements Serializable {

    public LogCasosJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
    public LogCasosJpaController(){
            emf = Persistence.createEntityManagerFactory("valbuenaAbogadosPU");
    }
    public void create(LogCasos logCasos) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(logCasos);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(LogCasos logCasos) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            logCasos = em.merge(logCasos);
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = logCasos.getId_Logcasos();
                if (findLogCasos(id) == null) {
                    throw new NonexistentEntityException("The logCasos with id " + id + " no longer exists.");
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
            LogCasos logCasos;
            try {
                logCasos = em.getReference(LogCasos.class, id);
                logCasos.getId_Logcasos();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The logCasos with id " + id + " no longer exists.", enfe);
            }
            em.remove(logCasos);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<LogCasos> findLogCasosEntities() {
        return findLogCasosEntities(true, -1, -1);
    }

    public List<LogCasos> findLogCasosEntities(int maxResults, int firstResult) {
        return findLogCasosEntities(false, maxResults, firstResult);
    }

    private List<LogCasos> findLogCasosEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(LogCasos.class));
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

    public LogCasos findLogCasos(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(LogCasos.class, id);
        } finally {
            em.close();
        }
    }

    public int getLogCasosCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<LogCasos> rt = cq.from(LogCasos.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
