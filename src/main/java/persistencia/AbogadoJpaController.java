/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import Logica.Abogado;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import Logica.Casos;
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
public class AbogadoJpaController implements Serializable {

    public AbogadoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
    public AbogadoJpaController(){
            emf = Persistence.createEntityManagerFactory("valbuenaAbogadosPU");
    }
    public void create(Abogado abogado) {
        if (abogado.getListaCasos() == null) {
            abogado.setListaCasos(new ArrayList<Casos>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            List<Casos> attachedListaCasos = new ArrayList<Casos>();
            for (Casos listaCasosCasosToAttach : abogado.getListaCasos()) {
                listaCasosCasosToAttach = em.getReference(listaCasosCasosToAttach.getClass(), listaCasosCasosToAttach.getId_casos());
                attachedListaCasos.add(listaCasosCasosToAttach);
            }
            abogado.setListaCasos(attachedListaCasos);
            em.persist(abogado);
            for (Casos listaCasosCasos : abogado.getListaCasos()) {
                Abogado oldAbogaOfListaCasosCasos = listaCasosCasos.getAboga();
                listaCasosCasos.setAboga(abogado);
                listaCasosCasos = em.merge(listaCasosCasos);
                if (oldAbogaOfListaCasosCasos != null) {
                    oldAbogaOfListaCasosCasos.getListaCasos().remove(listaCasosCasos);
                    oldAbogaOfListaCasosCasos = em.merge(oldAbogaOfListaCasosCasos);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Abogado abogado) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Abogado persistentAbogado = em.find(Abogado.class, abogado.getId());
            List<Casos> listaCasosOld = persistentAbogado.getListaCasos();
            List<Casos> listaCasosNew = abogado.getListaCasos();
            List<Casos> attachedListaCasosNew = new ArrayList<Casos>();
            for (Casos listaCasosNewCasosToAttach : listaCasosNew) {
                listaCasosNewCasosToAttach = em.getReference(listaCasosNewCasosToAttach.getClass(), listaCasosNewCasosToAttach.getId_casos());
                attachedListaCasosNew.add(listaCasosNewCasosToAttach);
            }
            listaCasosNew = attachedListaCasosNew;
            abogado.setListaCasos(listaCasosNew);
            abogado = em.merge(abogado);
            for (Casos listaCasosOldCasos : listaCasosOld) {
                if (!listaCasosNew.contains(listaCasosOldCasos)) {
                    listaCasosOldCasos.setAboga(null);
                    listaCasosOldCasos = em.merge(listaCasosOldCasos);
                }
            }
            for (Casos listaCasosNewCasos : listaCasosNew) {
                if (!listaCasosOld.contains(listaCasosNewCasos)) {
                    Abogado oldAbogaOfListaCasosNewCasos = listaCasosNewCasos.getAboga();
                    listaCasosNewCasos.setAboga(abogado);
                    listaCasosNewCasos = em.merge(listaCasosNewCasos);
                    if (oldAbogaOfListaCasosNewCasos != null && !oldAbogaOfListaCasosNewCasos.equals(abogado)) {
                        oldAbogaOfListaCasosNewCasos.getListaCasos().remove(listaCasosNewCasos);
                        oldAbogaOfListaCasosNewCasos = em.merge(oldAbogaOfListaCasosNewCasos);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = abogado.getId();
                if (findAbogado(id) == null) {
                    throw new NonexistentEntityException("The abogado with id " + id + " no longer exists.");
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
            Abogado abogado;
            try {
                abogado = em.getReference(Abogado.class, id);
                abogado.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The abogado with id " + id + " no longer exists.", enfe);
            }
            List<Casos> listaCasos = abogado.getListaCasos();
            for (Casos listaCasosCasos : listaCasos) {
                listaCasosCasos.setAboga(null);
                listaCasosCasos = em.merge(listaCasosCasos);
            }
            em.remove(abogado);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Abogado> findAbogadoEntities() {
        return findAbogadoEntities(true, -1, -1);
    }

    public List<Abogado> findAbogadoEntities(int maxResults, int firstResult) {
        return findAbogadoEntities(false, maxResults, firstResult);
    }

    private List<Abogado> findAbogadoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Abogado.class));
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

    public Abogado findAbogado(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Abogado.class, id);
        } finally {
            em.close();
        }
    }

    public int getAbogadoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Abogado> rt = cq.from(Abogado.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
