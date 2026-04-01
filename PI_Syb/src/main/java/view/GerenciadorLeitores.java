package view;

import dao.LeitoresDao;
import model.Emprestimos;
import model.Leitores;
import util.JPAUtil;

import javax.persistence.EntityManager;
import javax.swing.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class GerenciadorLeitores {
    public static void cadastrar() {
        EntityManager em = JPAUtil.getEntityManager();
        LeitoresDao leitoresDao = new LeitoresDao(em);

        String nomeLeitor = JOptionPane.showInputDialog("Digite o nome do leitor!");
        String foneLeitor = JOptionPane.showInputDialog("Digite o numero do telefone do leitor!");
        String emailLeitor = JOptionPane.showInputDialog("Digite o email do leitor!");
        String cpf = JOptionPane.showInputDialog("Digite o cpf do leitor!");
        Date dataNascimento;
        String resultado = JOptionPane.showInputDialog(null,"Data de nascimento (yyyy/MM/dd)");
        try {
            dataNascimento = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
        } catch (ParseException ex) {
            throw new RuntimeException(ex);
        }
        Date dataCadastro;
        resultado = JOptionPane.showInputDialog(null,"Data de cadastro (yyyy/MM/dd)");
        try {
            dataCadastro = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
        }catch (ParseException ex) {
            throw new RuntimeException(ex);
        }
        String endereco = JOptionPane.showInputDialog("Digite o endereço do leitor!");
        Leitores leitores = new Leitores(nomeLeitor,foneLeitor,emailLeitor,cpf,dataNascimento,dataCadastro,endereco);
        em.getTransaction().begin();
        leitoresDao.cadastrar(leitores);
        em.getTransaction().commit();
        em.close();
    }
    public static String consultar() {
        EntityManager em = JPAUtil.getEntityManager();
        LeitoresDao leitoresDao = new LeitoresDao(em);

        List<Leitores> todosRegistro = leitoresDao.buscarTodos();
        int tamanho = todosRegistro.size();
        String resultado = "ID \t Leitores   \t   Telefone  \t \tEmail \t \t  CPF \t \tNascimento  \t  Cadastro\t    Endereço\n";
        SimpleDateFormat sdfData = new SimpleDateFormat("dd-MM-yyyy");
        for (int i = 0; i < tamanho; i++) {
            resultado += todosRegistro.get(i).getIdLeitor() + "\t" +
                    todosRegistro.get(i).getNomeLeitor() + "\t" +
                    todosRegistro.get(i).getFoneLeitor() + "\t" +
                    todosRegistro.get(i).getEmailLeitor() + "\t" +
                    todosRegistro.get(i).getCpf() + " \t " +
                    sdfData.format(todosRegistro.get(i).getDataNascimento()) + "\t" +
                    sdfData.format(todosRegistro.get(i).getDataCadastro()) + "\t" +
                    todosRegistro.get(i).getEndereco() + "\n";
        }
        return resultado;
    }
    public static void alterar(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        LeitoresDao leitoresDao = new LeitoresDao(em);

        String botaoAlt [] = {"Todos os campos","Escolher um campo"};
        String botoes [] = {"Leitor","Telefone","Email","CPF","Data de nascimento","Data de cadastro","Endereço"};
        Leitores leitores = leitoresDao.buscarPorId(id);
        String nomeLeitor = leitores.getNomeLeitor();
        String foneLeitor = leitores.getFoneLeitor();
        String emailLeitor = leitores.getEmailLeitor();
        String cpf = leitores.getCpf();
        Date dataNascimento = leitores.getDataNascimento();
        Date dataCadastro = leitores.getDataCadastro();
        String endereco = leitores.getEndereco();

        int opcao = JOptionPane.showOptionDialog(null,"Escolha uma opção!","Escolher",
                0,1,null,botaoAlt,0);
        if (opcao == 0) {
            nomeLeitor = JOptionPane.showInputDialog("Digite o nome do leitor! - ("+nomeLeitor+")!");
            foneLeitor = JOptionPane.showInputDialog("Digite o numero do telefone do leitor - ("+foneLeitor+")!");
            emailLeitor = JOptionPane.showInputDialog("Digite o email do leitor - ("+emailLeitor+")!");
            cpf = JOptionPane.showInputDialog("Digite o cpf do leitor - ("+cpf+")!");
            String resultado = JOptionPane.showInputDialog(null, "Data de nascimento - ("+dataNascimento+")");
            try {
                dataNascimento = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
            } catch (ParseException ex) {
                throw new RuntimeException(ex);
            }
            resultado = JOptionPane.showInputDialog(null, "Data de cadastro - ("+dataCadastro+")");
            try {
                dataCadastro = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
            } catch (ParseException ex) {
                throw new RuntimeException(ex);
            }
            endereco = JOptionPane.showInputDialog("Digite o endereço do leitor - ("+endereco+")!");
        } else {
            int opcao2 = JOptionPane.showOptionDialog(null,"Escolha uma opção!","Escolha",
                    0,1,null,botoes,0);
            switch (opcao2) {
                case 0:
                    nomeLeitor = JOptionPane.showInputDialog("Digite o nome do leitor! - ("+nomeLeitor+")!");
                    break;
                case 1:
                    foneLeitor = JOptionPane.showInputDialog("Digite o numero do telefone do leitor - (" + foneLeitor + ")!");
                    break;
                case 2:
                    emailLeitor = JOptionPane.showInputDialog("Digite o email do leitor - ("+emailLeitor+")!");
                    break;
                case 3:
                    cpf = JOptionPane.showInputDialog("Digite o cpf do leitor - ("+cpf+")!");
                    break;
                case 4:
                    String resultado = JOptionPane.showInputDialog(null, "Data de nascimento - ("+dataNascimento+")");
                    try {
                        dataNascimento = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
                    } catch (ParseException ex) {
                        throw new RuntimeException(ex);
                    }
                    break;
                case 5:
                    resultado = JOptionPane.showInputDialog(null, "Data de cadastro - ("+dataCadastro+")");
                    try {
                        dataCadastro = new SimpleDateFormat("yyyy/MM/dd").parse(resultado);
                    } catch (ParseException ex) {
                        throw new RuntimeException(ex);
                    }
                    break;
                case 6:
                    endereco = JOptionPane.showInputDialog("Digite o endereço do leitor - ("+endereco+")!");
                    break;
            }
        }

        em.getTransaction().begin();
        leitores.setNomeLeitor(nomeLeitor);
        leitores.setFoneLeitor(foneLeitor);
        leitores.setEmailLeitor(emailLeitor);
        leitores.setCpf(cpf);
        leitores.setDataNascimento(dataNascimento);
        leitores.setDataCadastro(dataCadastro);
        leitores.setEndereco(endereco);
        em.getTransaction().commit();
        em.close();
    }
    public static int excluir(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        LeitoresDao leitoresDao = new LeitoresDao(em);

        List<Emprestimos> todosEmprestimos = leitoresDao.buscarPorLeitor(id);
        if (todosEmprestimos.size() !=0) {
            return 1;
        } else {

            Leitores leitores = leitoresDao.buscarPorId(id);
            em.getTransaction().begin();
            leitoresDao.excluir(leitores);
            em.getTransaction().commit();
            em.close();
            return 0;
        }
    }
}
