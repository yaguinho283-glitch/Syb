package view;

import dao.BibliotecariosDao;
import dao.EmprestimosDao;
import dao.LeitoresDao;
import dao.LivrosDao;
import model.Bibliotecarios;
import model.Emprestimos;
import model.Leitores;
import model.Livros;
import util.JPAUtil;

import javax.persistence.EntityManager;
import javax.swing.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class GerenciadorEmprestimos {
    public static void cadastrar() {
        EntityManager em = JPAUtil.getEntityManager();
        BibliotecariosDao bibliotecariosDao = new BibliotecariosDao(em);
        LivrosDao livrosDao = new LivrosDao(em);
        LeitoresDao leitoresDao = new LeitoresDao(em);
        EmprestimosDao emprestimosDao = new EmprestimosDao(em);

        Date dataInicio;
        String resultado = JOptionPane.showInputDialog(null,"Quando vai iniciar o emprestimo? (yyyy/MM/dd)");
        try {
            dataInicio = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
        } catch (ParseException ex) {
            throw new RuntimeException(ex);
        }
        Date dataDevolucao;
        resultado = JOptionPane.showInputDialog(null,"Quando vai ser a data de devolução? (yyyy/MM/dd)");
        try {
            dataDevolucao = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
        }catch (ParseException ex) {
            throw new RuntimeException(ex);
        }
        String statusLivro = JOptionPane.showInputDialog("Qual é o estado do livro?");

        resultado = GerenciadorBibliotecarios.consultar();
        JTextArea areaTexto = new JTextArea(10,53);
        areaTexto.setText(resultado);
        areaTexto.setEditable(false);
        JScrollPane painel = new JScrollPane(areaTexto);
        int idBibliotecario = Integer.parseInt(JOptionPane.showInputDialog(null,painel,"Digite o ID do tipo",1));

        resultado = GerenciadorLivros.consultar();
        areaTexto = new JTextArea(10,92);
        areaTexto.setText(resultado);
        painel = new JScrollPane(areaTexto);
        int idLivro = Integer.parseInt(JOptionPane.showInputDialog(null,painel,"Digite o ID do tipo",1));

        resultado = GerenciadorLeitores.consultar();
        areaTexto = new JTextArea(10,93);
        areaTexto.setText(resultado);
        painel = new JScrollPane(areaTexto);
        int idLeitor = Integer.parseInt(JOptionPane.showInputDialog(null,painel,"Digite o ID do tipo",1));

        Emprestimos emprestimos = new Emprestimos(idLivro,dataInicio,dataDevolucao,statusLivro,idLeitor,idBibliotecario);
        em.getTransaction().begin();
        emprestimosDao.cadastrar(emprestimos);
        em.getTransaction().commit();
        em.close();
    }
    public static String consultar() {
        EntityManager em = JPAUtil.getEntityManager();
        BibliotecariosDao bibliotecariosDao = new BibliotecariosDao(em);
        LivrosDao livrosDao = new LivrosDao(em);
        LeitoresDao leitoresDao = new LeitoresDao(em);
        EmprestimosDao emprestimosDao = new EmprestimosDao(em);
        List<Emprestimos> todosRegistro = emprestimosDao.buscarTodos();
        int tamanho = todosRegistro.size();
        String resultado = "ID \t Inicio \t Devoluçao \t Estado\tBibliotecario\t\t Titulo\t\tExemplares \t Leitor \t Email \t\t CPF \n";
        SimpleDateFormat sdfData = new SimpleDateFormat("dd-MM-yyyy");
        for (int i = 0; i < tamanho; i++) {
            Bibliotecarios bibliotecarios = bibliotecariosDao.buscarPorId(todosRegistro.get(i).getIdBibliotecario());
            Livros livros = livrosDao.buscarPorId(todosRegistro.get(i).getIdLivro());
            Leitores leitores = leitoresDao.buscarPorId(todosRegistro.get(i).getIdLeitor());
            resultado += todosRegistro.get(i).getIdEmprestimo() + "\t" +
                    sdfData.format(todosRegistro.get(i).getDataInicio()) + "\t" +
                    sdfData.format(todosRegistro.get(i).getDataDevolucao()) + "\t" +
                    todosRegistro.get(i).getStatusLivro() + "\t" +
                    bibliotecarios.getNomeBibliotecario() + "\t" +
                    livros.getTitulo() + "\t" +
                    livros.getExemplares() + "\t" +
                    leitores.getNomeLeitor() + "\t" +
                    leitores.getEmailLeitor() + "\t" +
                    leitores.getCpf() + "\n";
        }
        return resultado;
    }
    public static void alterar(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        EmprestimosDao emprestimosDao = new EmprestimosDao(em);

        String botaoAlt [] = {"Todos os campos","Escolher um campo"};
        String botoes [] = {"Data de inicio","Data de devolução","Status do livro"};
        Emprestimos emprestimos = emprestimosDao.buscarPorId(id);
        Date dataInicio = emprestimos.getDataInicio();
        Date dataDevolucao = emprestimos.getDataDevolucao();
        String statusLivro = emprestimos.getStatusLivro();

        int opcao = JOptionPane.showOptionDialog(null,"Escolha uma opção!","Escolher",
                0,1,null,botaoAlt,0);
        if (opcao == 0) {
            String resultado = JOptionPane.showInputDialog(null,"Quando vai iniciar o emprestimo? - ("+dataInicio+")");
            try {
                dataInicio = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
            } catch (ParseException ex) {
                throw new RuntimeException(ex);
            }
            resultado = JOptionPane.showInputDialog(null,"Quando vai ser a data de devolução? - ("+dataDevolucao+")");
            try {
                dataDevolucao = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
            }catch (ParseException ex) {
                throw new RuntimeException(ex);
            }
            statusLivro = JOptionPane.showInputDialog("Qual é o estado do livro? - ("+statusLivro+")");
        } else {
            int opcao2 = JOptionPane.showOptionDialog(null,"Escolha uma opção!","Escolha",
                    0,1,null,botoes,0);
            switch(opcao2) {
                case 0:
                    String resultado = JOptionPane.showInputDialog(null,"Quando vai iniciar o emprestimo? - ("+dataInicio+")");
                    try {
                        dataInicio = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
                    } catch (ParseException ex) {
                        throw new RuntimeException(ex);
                    }
                    break;
                case 1:
                    resultado = JOptionPane.showInputDialog(null,"Quando vai ser a data de devolução? - ("+dataDevolucao+")");
                    try {
                        dataDevolucao = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
                    }catch (ParseException ex) {
                        throw new RuntimeException(ex);
                    }
                    break;
                case 2:
                    statusLivro = JOptionPane.showInputDialog("Qual é o estado do livro? - ("+statusLivro+")");
                    break;
            }
        }

        em.getTransaction().begin();
        emprestimos.setDataInicio(dataInicio);
        emprestimos.setDataDevolucao(dataDevolucao);
        emprestimos.setStatusLivro(statusLivro);
        em.getTransaction().commit();
        em.close();
    }
    public static void excluir(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        EmprestimosDao emprestimosDao = new EmprestimosDao(em);

        Emprestimos emprestimos = emprestimosDao.buscarPorId(id);
        em.getTransaction().begin();
        emprestimosDao.excluir(emprestimos);
        em.getTransaction().commit();
        em.close();
    }
}
