package dao;

import model.Emprestimos;
import model.Emprestimos;

import javax.persistence.EntityManager;
import java.util.List;

public class EmprestimosDao {
    private EntityManager em;

    public EmprestimosDao(EntityManager em) {
        this.em = em;
    }
    public void cadastrar(Emprestimos emprestimos) {
        this.em.persist(emprestimos);
    }
    public List<Emprestimos> buscarTodos () {
        String jpql = "SELECT t FROM Emprestimos t";
        return em.createQuery(jpql, Emprestimos.class).getResultList();
    }
    public Emprestimos buscarPorId(int id) {
        return em.find(Emprestimos.class, id);
    }
    public void alterar (Emprestimos emprestimos) {
        this.em.merge(emprestimos);
    }
    public void excluir(Emprestimos emprestimos) {
        this.em.merge(emprestimos);
        this.em.remove(emprestimos);
    }
}
