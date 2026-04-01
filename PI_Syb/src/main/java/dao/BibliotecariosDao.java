package dao;

import model.Bibliotecarios;
import model.Emprestimos;

import javax.persistence.EntityManager;
import java.util.List;

public class BibliotecariosDao {
    private EntityManager em;

    public BibliotecariosDao (EntityManager em) {
        this.em = em;
    }
    public void cadastrar(Bibliotecarios bibliotecarios) {
        this.em.persist(bibliotecarios);
    }
    public List<Bibliotecarios> buscarTodos () {
        String jpql = "SELECT t FROM Bibliotecarios t";
        return em.createQuery(jpql, Bibliotecarios.class).getResultList();
    }
    public Bibliotecarios buscarPorId(int id) {
        return em.find(Bibliotecarios.class, id);
    }
    public void alterar (Bibliotecarios bibliotecarios) {
        this.em.merge(bibliotecarios);
    }
    public void excluir(Bibliotecarios bibliotecarios) {
        this.em.merge(bibliotecarios);
        this.em.remove(bibliotecarios);
    }
    public List<Emprestimos> buscarPorBibliotecarios (int idBibliotecario) {
        String jpql = "SELECT t FROM Emprestimos t WHERE t.idBibliotecario = :idBibliotecario";
        return em.createQuery(jpql, Emprestimos.class)
                .setParameter("idBibliotecario",idBibliotecario)
                .getResultList();
    }
}
