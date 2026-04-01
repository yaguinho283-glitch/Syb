package view;

import dao.BibliotecariosDao;
import model.Bibliotecarios;
import model.Emprestimos;
import util.JPAUtil;

import javax.persistence.EntityManager;
import javax.swing.*;
import javax.swing.text.html.parser.Entity;
import java.util.List;

public class GerenciadorBibliotecarios {
    public static void cadastrar() {
        EntityManager em = JPAUtil.getEntityManager();
        BibliotecariosDao bibliotecariosDao = new BibliotecariosDao(em);

        String nomeBibliotecario = JOptionPane.showInputDialog("Digite o nome do bibliotecario!");
        String foneBibliotecario = JOptionPane.showInputDialog("Digite o numero do telefone do bibliotecario");
        String email = JOptionPane.showInputDialog("Digite o email do bibliotecario");
        Bibliotecarios bibliotecarios = new Bibliotecarios(email, foneBibliotecario,nomeBibliotecario);
        em.getTransaction().begin();
        bibliotecariosDao.cadastrar(bibliotecarios);
        em.getTransaction().commit();
        em.close();
    }
    public static String consultar() {
        EntityManager em = JPAUtil.getEntityManager();
        BibliotecariosDao bibliotecariosDao = new BibliotecariosDao(em);

        List<Bibliotecarios> todosRegistro = bibliotecariosDao.buscarTodos();
        int tamanho = todosRegistro.size();
        String resultado = "ID \t Bibliotecarios \t  \t  Numero  \t     \t   email \n";
        for (int i = 0 ; i < tamanho ; i++) {
            resultado += todosRegistro.get(i).getIdBibliotecario() + "\t" +
                    todosRegistro.get(i).getNomeBibliotecario() + "\t" +
                    todosRegistro.get(i).getFoneBibliotecario() + "\t" +
                    todosRegistro.get(i).getEmail() + "\n";
        }
        return resultado;
    }
    public static void alterar(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        BibliotecariosDao bibliotecariosDao = new BibliotecariosDao(em);

        String botaoAlt [] = {"Todos os campos","Escolher um campo"};
        String botoes [] = {"Bibliotecario","telefone","Email"};
        Bibliotecarios bibliotecarios = bibliotecariosDao.buscarPorId(id);
        String nomeBibliotecario = bibliotecarios.getNomeBibliotecario();
        String foneBibliotecario = bibliotecarios.getFoneBibliotecario();
        String email = bibliotecarios.getEmail();

        int opcao = JOptionPane.showOptionDialog(null,"Escolha uma opção!","Escolher",
                0,1,null,botaoAlt,0);
        if (opcao == 0) {
            nomeBibliotecario = JOptionPane.showInputDialog("Digite o nome do bibliotecario - ("+nomeBibliotecario+")!");
            foneBibliotecario = JOptionPane.showInputDialog("Digite o numero do telefone do bibliotecario - ("+foneBibliotecario+")!");
            email = JOptionPane.showInputDialog("Digite o email do bibliotecario! -("+email+")");
        } else {
            int opcao2 = JOptionPane.showOptionDialog(null,"Escolha uma opção!","Escolha",
                    0,1,null,botoes,0);
            switch (opcao2) {
                case 0:

                    nomeBibliotecario = JOptionPane.showInputDialog("Digite o nome do bibliotecario - (" + nomeBibliotecario + ")!");
                    break;
                case 1:
                    foneBibliotecario = JOptionPane.showInputDialog("Digite o numero do telefone do bibliotecario - (" + foneBibliotecario + ")!");
                    break;
                case 2:
                    email = JOptionPane.showInputDialog("Digite o email do bibliotecario! -(" + email + ")");
                    break;
            }
        }

        em.getTransaction().begin();
        bibliotecarios.setNomeBibliotecario(nomeBibliotecario);
        bibliotecarios.setFoneBibliotecario(foneBibliotecario);
        bibliotecarios.setEmail(email);
        em.getTransaction().commit();
        em.close();
    }
    public static int excluir(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        BibliotecariosDao bibliotecariosDao = new BibliotecariosDao(em);

        List<Emprestimos> todosEmprestimos = bibliotecariosDao.buscarPorBibliotecarios(id);
        if (todosEmprestimos.size() !=0) {
            return 1;
        } else {
            Bibliotecarios bibliotecarios = bibliotecariosDao.buscarPorId(id);
            em.getTransaction().begin();
            bibliotecariosDao.excluir(bibliotecarios);
            em.getTransaction().commit();
            em.close();
            return 0;
        }
    }
}
