package dao;

import model.Emprestimos;
import model.Leitores;

import javax.persistence.EntityManager;
import java.util.List;

public class LeitoresDao {
    private EntityManager em;

    public LeitoresDao(EntityManager em) {
        this.em = em;
    }
    public void cadastrar(Leitores leitores) {
        this.em.persist(leitores);
    }
    public List<Leitores> buscarTodos () {
        String jpql = "SELECT t FROM Leitores t";
        return em.createQuery(jpql, Leitores.class).getResultList();
    }
    public Leitores buscarPorId(int id) {
        return em.find(Leitores.class, id);
    }
    public void alterar (Leitores leitores) {
        this.em.merge(leitores);
    }
    public void excluir(Leitores leitores) {
        this.em.merge(leitores);
        this.em.remove(leitores);
    }
    public List<Emprestimos> buscarPorLeitor (int idLeitor) {
        String jpql = "SELECT t FROM Emprestimos t WHERE t.idLeitor = :idLeitor";
        return em.createQuery(jpql, Emprestimos.class)
                .setParameter("idLeitor",idLeitor)
                .getResultList();
    }
}
