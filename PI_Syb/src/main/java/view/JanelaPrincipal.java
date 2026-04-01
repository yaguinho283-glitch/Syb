package view;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaPrincipal implements ActionListener {
    JMenuItem sair, leitorCad, leitorCons, leitorAlt, leitorExc,
            livroCad, livroCons, livroAlt, livroExc,
            bibliotecarioCad, bibliotecarioCons, bibliotecarioAlt, bibliotecarioExc,
            emprestimoCad, emprestimoCons, emprestimoAlt, emprestimoExc,
            reservaCad, reservaCons, reservaAlt, reservaExc;

    public JanelaPrincipal() {

        JFrame janela = new JFrame("SYB (SYstema de Biblioteca)!");
        janela.setSize(450, 200);

        janela.setLocationRelativeTo(null);


        JMenuBar jMenuBar = new JMenuBar();
        janela.setJMenuBar(jMenuBar);

        // Instaciar no menu
        JMenu cadastro = new JMenu("Cadastrar");
        JMenu consulta = new JMenu("Consultar");
        JMenu alterar = new JMenu("Alterar");
        JMenu excluir = new JMenu("Excluir");
        JMenu encerrar = new JMenu("Finalizar");

        // Adicionar no menu
        jMenuBar.add(cadastro);
        jMenuBar.add(consulta);
        jMenuBar.add(alterar);
        jMenuBar.add(excluir);
        jMenuBar.add(encerrar);

        // Instaciar os itens do menu

        //Sair
        sair = new JMenuItem("Sair");

        encerrar.add(sair);
        //Leitor
        leitorCad = new JMenuItem("Leitor");
        leitorCons = new JMenuItem("Leitor");
        leitorAlt = new JMenuItem("Leitor");
        leitorExc = new JMenuItem("Leitor");

        cadastro.add(leitorCad);
        consulta.add(leitorCons);
        alterar.add(leitorAlt);
        excluir.add(leitorExc);

        //Livro
        livroCad = new JMenuItem("Livro");
        livroCons = new JMenuItem("Livro");
        livroAlt = new JMenuItem("Livro");
        livroExc = new JMenuItem("Livro");

        cadastro.add(livroCad);
        consulta.add(livroCons);
        alterar.add(livroAlt);
        excluir.add(livroExc);

        //Biblioteca
        bibliotecarioCad = new JMenuItem("Bibliotecario");
        bibliotecarioCons = new JMenuItem("Bibliotecario");
        bibliotecarioAlt = new JMenuItem("Bibliotecario");
        bibliotecarioExc = new JMenuItem("Bibliotecario");

        cadastro.add(bibliotecarioCad);
        consulta.add(bibliotecarioCons);
        alterar.add(bibliotecarioAlt);
        excluir.add(bibliotecarioExc);

        //Emprestimo
        emprestimoCad = new JMenuItem("Emprestimo");
        emprestimoCons = new JMenuItem("Emprestimo");
        emprestimoAlt = new JMenuItem("Emprestimo");
        emprestimoExc = new JMenuItem("Emprestimo");

        cadastro.add(emprestimoCad);
        consulta.add(emprestimoCons);
        alterar.add(emprestimoAlt);
        excluir.add(emprestimoExc);

        //Reserva
        reservaCad = new JMenuItem("Reserva");
        reservaCons = new JMenuItem("Reserva");
        reservaAlt = new JMenuItem("Reserva");
        reservaExc = new JMenuItem("Reserva");

        cadastro.add(reservaCad);
        consulta.add(reservaCons);
        alterar.add(reservaAlt);
        excluir.add(reservaExc);

        //Ação ao meno item!!!!
        sair.addActionListener(this);
        leitorCad.addActionListener(this);
        leitorCons.addActionListener(this);
        leitorAlt.addActionListener(this);
        leitorExc.addActionListener(this);

        livroCad.addActionListener(this);
        livroCons.addActionListener(this);
        livroAlt.addActionListener(this);
        livroExc.addActionListener(this);

        bibliotecarioCad.addActionListener(this);
        bibliotecarioCons.addActionListener(this);
        bibliotecarioAlt.addActionListener(this);
        bibliotecarioExc.addActionListener(this);

        emprestimoCad.addActionListener(this);
        emprestimoCons.addActionListener(this);
        emprestimoAlt.addActionListener(this);
        emprestimoExc.addActionListener(this);

        reservaCad.addActionListener(this);
        reservaCons.addActionListener(this);
        reservaAlt.addActionListener(this);
        reservaExc.addActionListener(this);


        //Sempre colocar no final do construtor
        janela.setVisible(true); //Frame visivel
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //Encerra no X!!

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int id = 0,result =0;
        String resultado ="";
        JTextArea areaTexto = new JTextArea(10,93);
        areaTexto.setEditable(false);
        if (e.getSource() == sair) {
            JOptionPane.showMessageDialog(null, "Proceso finalizado com sucesso! " +
                    "\nTenha um bom dia, boa tarde e uma boa noite!");
            System.exit(0); //Encerra
        } else if (e.getSource() == leitorCad) {
            GerenciadorLeitores.cadastrar();
            JOptionPane.showMessageDialog(null,"Leitor cadastrado com sucesso!");
        } else if (e.getSource() == leitorCons) {
            areaTexto = new JTextArea(10,93);
            resultado = GerenciadorLeitores.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);
            JOptionPane.showMessageDialog(null,painel);
        } else if (e.getSource() == leitorAlt) {
            areaTexto = new JTextArea(10,93);
            resultado = GerenciadorLeitores.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);
                        id = Integer.parseInt(JOptionPane.showInputDialog(null,
                                painel,"Digite o ID que deseja alterar!",1));

            GerenciadorLeitores.alterar(id);
            JOptionPane.showMessageDialog(null,
                    "Registro alterado com sucesso!");
        } else if (e.getSource() == leitorExc) {
            areaTexto = new JTextArea(10,93);
            resultado = GerenciadorLeitores.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);


            id = Integer.parseInt(JOptionPane.showInputDialog(null,
                    painel,"Digite o ID que deseja excluir!",1));
           result =  GerenciadorLeitores.excluir(id);
            if (result == 1) {
                JOptionPane.showMessageDialog(null,
                        "Reistro não pode ser excluído" +
                                " Pois está sendo utilizado em outra tabela!");
            } else {
                JOptionPane.showMessageDialog(null,
                        "Registro excluido com sucesos!");
            }

        }
        else if (e.getSource() == livroCad) {
            GerenciadorLivros.cadastrar();
            JOptionPane.showMessageDialog(null,"Livros cadastrado com sucesso!");
        } else if (e.getSource() == livroCons) {
            areaTexto = new JTextArea(10,92);
            resultado = GerenciadorLivros.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);
            JOptionPane.showMessageDialog(null,painel);
        } else if (e.getSource() == livroAlt) {
            areaTexto = new JTextArea(10,92);
            resultado = GerenciadorLivros.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);
            id = Integer.parseInt(JOptionPane.showInputDialog(null,
                    painel,"Digite o ID que deseja alterar!",1));

            GerenciadorLivros.alterar(id);
            JOptionPane.showMessageDialog(null,
                    "Registro alterado com sucesso!");
        } else if (e.getSource() == livroExc) {
            areaTexto = new JTextArea(10,92);
            resultado = GerenciadorLivros.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);

            id = Integer.parseInt(JOptionPane.showInputDialog(null,
                    painel,"Digite o ID que deseja excluir!",1));
             result =GerenciadorLivros.excluir(id);
            if (result == 1) {
                JOptionPane.showMessageDialog(null,
                        "Reistro não pode ser excluído" +
                                " Pois está sendo utilizado em outra tabela!");
            } else {
                JOptionPane.showMessageDialog(null,
                        "Registro excluido com sucesos!");
            }
        }
        else if (e.getSource() == bibliotecarioCad) {
            GerenciadorBibliotecarios.cadastrar();
            JOptionPane.showMessageDialog(null,"Bibliotecario cadastrado com sucesso!");
        } else if (e.getSource() == bibliotecarioCons) {
            areaTexto = new JTextArea(10,53);
            resultado = GerenciadorBibliotecarios.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);
            JOptionPane.showMessageDialog(null,painel);
        } else if (e.getSource() == bibliotecarioAlt) {
            areaTexto = new JTextArea(10,53);
            resultado = GerenciadorBibliotecarios.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);
            id = Integer.parseInt(JOptionPane.showInputDialog(null,
                    painel,"Digite o ID que deseja alterar!",1));

            GerenciadorBibliotecarios.alterar(id);
            JOptionPane.showMessageDialog(null,
                    "Registro alterado com sucesso!");
        } else if (e.getSource() == bibliotecarioExc) {
            areaTexto = new JTextArea(10,53);
            resultado = GerenciadorBibliotecarios.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);

            id = Integer.parseInt(JOptionPane.showInputDialog(null,
                    painel,"Digite o ID que deseja excluir",1));
             result = GerenciadorBibliotecarios.excluir(id);
            if (result == 1) {
                JOptionPane.showMessageDialog(null,
                        "Reistro não pode ser excluído" +
                                " Pois está sendo utilizado em outra tabela!");
            } else {
                JOptionPane.showMessageDialog(null,
                        "Registro excluido com sucesos!");
            }
        }
        else if (e.getSource() == emprestimoCad) {
            GerenciadorEmprestimos.cadastrar();
            JOptionPane.showMessageDialog(null,"Emprestimo cadastrado com sucesso!");
        } else if (e.getSource() == emprestimoCons) {
            areaTexto = new JTextArea(10,105);
            resultado = GerenciadorEmprestimos.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);
            JOptionPane.showMessageDialog(null,painel);
        } else if (e.getSource() == emprestimoAlt) {
            areaTexto = new JTextArea(10,105);
            resultado = GerenciadorEmprestimos.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);
            id = Integer.parseInt(JOptionPane.showInputDialog(null,
                    painel,"Digite o ID que deseja alterar!",1));

            GerenciadorEmprestimos.alterar(id);
            JOptionPane.showMessageDialog(null,
                    "Registro alterado com sucesso!");
        } else if (e.getSource() == emprestimoExc) {
            areaTexto = new JTextArea(10,105);
            resultado = GerenciadorEmprestimos.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);

            id = Integer.parseInt(JOptionPane.showInputDialog(null,
                    painel,"Digite o ID que deseja excluir",1));
            GerenciadorEmprestimos.excluir(id);
            JOptionPane.showMessageDialog(null,
                    "Registro excluido com sucesos!");
        }
        else if (e.getSource() == reservaCad) {
            GerenciadorReservas.cadastrar();
            JOptionPane.showMessageDialog(null,"Reserva cadastrado com sucesso!");
        } else if (e.getSource() == reservaCons) {
            areaTexto = new JTextArea(10,45);
            resultado = GerenciadorReservas.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);
            JOptionPane.showMessageDialog(null,painel);
        } else if (e.getSource() == reservaAlt) {
            areaTexto = new JTextArea(10,45);
            resultado = GerenciadorReservas.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);
            id = Integer.parseInt(JOptionPane.showInputDialog(null,
                    painel,"Digite o ID que deseja alterar!",1));

            GerenciadorReservas.alterar(id);
            JOptionPane.showMessageDialog(null,
                    "Registro alterado com sucesso!");
        } else if (e.getSource() == reservaExc) {
            areaTexto = new JTextArea(10,45);
            resultado = GerenciadorReservas.consultar();
            areaTexto.setText(resultado);
            areaTexto.setEditable(false);
            JScrollPane painel = new JScrollPane(areaTexto);

            id = Integer.parseInt(JOptionPane.showInputDialog(null,
                    painel,"Digite o ID que deseja excluir!",1));
            GerenciadorReservas.excluir(id);
            JOptionPane.showMessageDialog(null,
                    "Registro excluido com sucesos!");
        }
    }
}