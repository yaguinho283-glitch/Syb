package view;

import dao.*;
import model.*;
import util.JPAUtil;

import javax.persistence.EntityManager;
import javax.swing.*;
import java.security.interfaces.DSAKey;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class GerenciadorReservas {
    public static void cadastrar() {
        EntityManager em = JPAUtil.getEntityManager();
        EmprestimosDao emprestimosDao = new EmprestimosDao(em);
        BibliotecariosDao bibliotecariosDao = new BibliotecariosDao(em);
        LeitoresDao leitoresDao = new LeitoresDao(em);
        LivrosDao livrosDao = new LivrosDao(em);
        ReservasDao reservasDao = new ReservasDao(em);

        Date dataReserva;
        String resultado = JOptionPane.showInputDialog(null,
                "Quando vai ser o inicio da reserva? (yyyy/MM/dd)");
        try {
            dataReserva = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
        } catch (ParseException ex) {
            throw new RuntimeException(ex);
        }
        resultado = GerenciadorEmprestimos.consultar();
        JTextArea areaTexto = new JTextArea(10,60);
        areaTexto.setText(resultado);
        areaTexto.setEditable(false);
        JScrollPane painel = new JScrollPane(areaTexto);
        int idEmprestimo = Integer.parseInt(JOptionPane.showInputDialog(null,painel,"Digite o ID do tipo",1));


        Reservas reservas = new Reservas(dataReserva,idEmprestimo);
        em.getTransaction().begin();
        reservasDao.cadastrar(reservas);
        em.getTransaction().commit();
        em.close();
    }
    public static String consultar() {
        EntityManager em =JPAUtil.getEntityManager();
        EmprestimosDao emprestimosDao = new EmprestimosDao(em);
        BibliotecariosDao bibliotecariosDao = new BibliotecariosDao(em);
        LivrosDao livrosDao = new LivrosDao(em);
        LeitoresDao leitoresDao = new LeitoresDao(em);
        ReservasDao reservasDao = new ReservasDao(em);
        List<Reservas> todosRegistros = reservasDao.buscarTodos();
        int tamanho = todosRegistros.size();
        String resultado = "ID \t Reserva\tTitulo\t\tExemplares \t Leitores \n";
        SimpleDateFormat sdfData = new SimpleDateFormat("dd-MM-yyyy");
        for (int i = 0; i < tamanho; i++) {
            Emprestimos emprestimos = emprestimosDao.buscarPorId(todosRegistros.get(i).getIdEmprestimo());
            Livros livros = livrosDao.buscarPorId(emprestimos.getIdLivro());
            Bibliotecarios bibliotecarios = bibliotecariosDao.buscarPorId(emprestimos.getIdBibliotecario());
            Leitores leitores = leitoresDao.buscarPorId(emprestimos.getIdLeitor());
            resultado += todosRegistros.get(i).getIdReserva() + "\t" +
                    sdfData.format(todosRegistros.get(i).getDataReserva()) + "\t" +
                    livros.getTitulo() + "\t" +
                    livros.getExemplares() + "\t" +
                    leitores.getNomeLeitor() + "\n";
        }
        return resultado;
    }

    public static void alterar(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        ReservasDao reservasDao = new ReservasDao(em);

        Reservas reservas = reservasDao.buscarPorId(id);
        Date dataReserva = reservas.getDataReserva();

            String resultado = JOptionPane.showInputDialog(null,
                    "Quando vai ser o inicio da reserva? - ("+dataReserva+")");
            try {
                dataReserva = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
            } catch (ParseException ex) {
                throw new RuntimeException(ex);
            }

        em.getTransaction().begin();
        reservas.setDataReserva(dataReserva);
        em.getTransaction().commit();
        em.close();
    }
    public static void excluir(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        ReservasDao reservasDao = new ReservasDao(em);

        Reservas reservas = reservasDao.buscarPorId(id);
        em.getTransaction().begin();
        reservasDao.excluir(reservas);
        em.getTransaction().commit();
        em.close();
    }

}
