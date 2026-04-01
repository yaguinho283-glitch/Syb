package view;

import dao.BibliotecariosDao;
import dao.LivrosDao;
import model.Emprestimos;
import model.Livros;
import util.JPAUtil;

import javax.persistence.EntityManager;
import javax.swing.*;
import java.util.List;

public class GerenciadorLivros {
    public static void cadastrar() {
        EntityManager em = JPAUtil.getEntityManager();
        LivrosDao livrosDao = new LivrosDao(em);

        String titulo = JOptionPane.showInputDialog("Digite o titulo do livro!");
        String anoPublicacao = JOptionPane.showInputDialog("Digite o ano de publicação!");
        String autores = JOptionPane.showInputDialog("Digite o nome do autor(a) do livro!");
        String genero = JOptionPane.showInputDialog("Digite qual é o genero do livro!");
        String sinopse = JOptionPane.showInputDialog("Digite qual é a sinopse do livro!");
        int exemplares = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de livros que possuem no estoque!"));
        String editora = JOptionPane.showInputDialog("Digite quem é a editora do livro!");
        Livros livros = new Livros(titulo, anoPublicacao, autores, genero, sinopse, exemplares, editora);
        em.getTransaction().begin();
        livrosDao.cadastrar(livros);
        em.getTransaction().commit();
        em.close();
    }

    public static String consultar() {
        EntityManager em = JPAUtil.getEntityManager();
        LivrosDao livrosDao = new LivrosDao(em);

        List<Livros> todosRegistro = livrosDao.buscarTodos();
        int tamanho = todosRegistro.size();
        String resultado = "ID \t  Titulo \t\tPublicação \t Autor \t Genero \t\t Sinopse\t \tExemplares \t Editora \n ";
        for (int i = 0; i < tamanho; i++) {
            resultado += todosRegistro.get(i).getIdLivro() + "\t" +
                    todosRegistro.get(i).getTitulo() + "\t" +
                    todosRegistro.get(i).getAnoPublicacao() + "\t" +
                    todosRegistro.get(i).getAutores() + "\t" +
                    todosRegistro.get(i).getGenero() + "\t" +
                    todosRegistro.get(i).getSinopse() + "\t" +
                    todosRegistro.get(i).getExemplares() + "\t" +
                    todosRegistro.get(i).getEditora() + "\n";
        }
        return resultado;
    }
    public static void alterar(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        LivrosDao livrosDao = new LivrosDao(em);
        String botaoAlt [] = {"Todos os campos","Escolher um campo"};
        String botoes [] = {"Titulo","Ano publicação","Autora","Genero","Sinopse","Exemplares","Editora"};
        Livros livros = livrosDao.buscarPorId(id);
        String titulo = livros.getTitulo();
        String anoPublicacao = livros.getAnoPublicacao();
        String autores = livros.getAutores();
        String genero = livros.getGenero();
        String sinopse = livros.getSinopse();
        int exemplares = livros.getExemplares();
        String editora = livros.getEditora();

        int opcao = JOptionPane.showOptionDialog(null,"Escolha uma opção!","Escolha",
                0,1,null,botaoAlt,0);
        if (opcao == 0) {
             titulo = JOptionPane.showInputDialog("Digite o titulo do livro - (" + titulo+")!");
             anoPublicacao = JOptionPane.showInputDialog("Digite o ano de publicação - (" + anoPublicacao+")!");
             autores = JOptionPane.showInputDialog("Digite o nome do autor(a) do livro - (" + autores +")!");
             genero = JOptionPane.showInputDialog("Digite qual é o genero do livro - (" + genero+")!");
             sinopse = JOptionPane.showInputDialog("Digite qual é a sinopse do livro - (" + sinopse+")!");
             exemplares = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de livros que possuem no estoque - (" + exemplares+")!"));
             editora = JOptionPane.showInputDialog("Digite quem é a editora do livro - ("+editora+")!");
        } else {
            int opcao2 = JOptionPane.showOptionDialog(null,"Escolha uma opção!","Escolha",
                    0,1,null,botoes,0);
            switch (opcao2) {
                case 0:
                    titulo = JOptionPane.showInputDialog("Digite o titulo do livro - (" + titulo+")!");
                    break;
                case 1:
                    anoPublicacao = JOptionPane.showInputDialog("Digite o ano de publicação - (" + anoPublicacao+")!");
                    break;
                case 2:
                    autores = JOptionPane.showInputDialog("Digite o nome do autor(a) do livro - (" + autores +")!");
                    break;
                case 3:
                    genero = JOptionPane.showInputDialog("Digite qual é o genero do livro - (" + genero+")!");
                    break;
                case 4:
                    sinopse = JOptionPane.showInputDialog("Digite qual é a sinopse do livro - (" + sinopse+")!");
                    break;
                case 5:
                    exemplares = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de livros que possuem no estoque - (" + exemplares+")!"));
                    break;
                case 6:
                    editora = JOptionPane.showInputDialog("Digite quem é a editora do livro - ("+editora+")!");
                    break;
            }
        }

        em.getTransaction().begin();
        livros.setTitulo(titulo);
        livros.setAnoPublicacao(anoPublicacao);
        livros.setAutores(autores);
        livros.setGenero(genero);
        livros.setSinopse(sinopse);
        livros.setExemplares(exemplares);
        livros.setEditora(editora);
        em.getTransaction().commit();
        em.close();
    }
    public static int excluir(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        LivrosDao livrosDao = new LivrosDao(em);

        List<Emprestimos> todosEmprestimos = livrosDao.buscarPorLivros(id);
        if (todosEmprestimos.size() !=0) {
            return 1;
        }else {
            Livros livros = livrosDao.buscarPorId(id);
            em.getTransaction().begin();
            livrosDao.excluir(livros);
            em.getTransaction().commit();
            em.close();
            return 0;
        }
    }
}