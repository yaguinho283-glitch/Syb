package dao;

import model.Emprestimos;
import model.Livros;
import model.Livros;
import model.Livros;

import javax.persistence.EntityManager;
import java.util.List;

public class LivrosDao {
    private EntityManager em;

    public LivrosDao(EntityManager em) {
        this.em = em;
    }
    public void cadastrar(Livros livros) {
        this.em.persist(livros);
    }
    public List<Livros> buscarTodos () {
        String jpql = "SELECT t FROM Livros t";
        return em.createQuery(jpql, Livros.class).getResultList();
    }
    public Livros buscarPorId(int id) {
        return em.find(Livros.class, id);
    }
    public void alterar (Livros livros) {
        this.em.merge(livros);
    }
    public void excluir(Livros livros) {
        this.em.merge(livros);
        this.em.remove(livros);
    }
    public List<Emprestimos> buscarPorLivros (int idLivro) {
        String jpql = "SELECT t FROM Emprestimos t WHERE t.idLivro = :idLivro";
        return em.createQuery(jpql, Emprestimos.class)
                .setParameter("idLivro",idLivro)
                .getResultList();
    }
}
