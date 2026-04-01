package dao;

import model.Emprestimos;
import model.Reservas;
import model.Reservas;

import javax.persistence.EntityManager;
import java.util.List;

public class ReservasDao {
    private EntityManager em;

    public ReservasDao(EntityManager em) {
        this.em = em;
    }
    public void cadastrar(Reservas reservas) {
        this.em.persist(reservas);
    }
    public List<Reservas> buscarTodos () {
        String jpql = "SELECT t FROM Reservas t";
        return em.createQuery(jpql,Reservas.class).getResultList();
    }
    public Reservas buscarPorId(int id) {
        return em.find(Reservas.class, id);
    }
    public void alterar (Reservas reservas) {
        this.em.merge(reservas);
    }
    public void excluir(Reservas reservas) {
        this.em.merge(reservas);
        this.em.remove(reservas);
    }

}

