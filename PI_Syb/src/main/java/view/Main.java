package view;

import javax.persistence.GeneratedValue;
import javax.swing.*;

public class Main {
    static void main(String[] args) {
        JOptionPane.showMessageDialog(null,"Olá, você está usando o Syb, Um sistema de biblioteca!\n" +
                "Gostaria que você se divertisse durante o uso Desse software!");
        new JanelaPrincipal();
        /*
        String [] botoes = {"Cadastrar", "Consultar","Alterar","Excluir","Sair"};
        String [] botoesTab = {"Livros","Leitores","Bibliotecarios","Reservas","Emprestimos"};
        int opcao, opcaoTab, id=0, result = 0;
        String resultado = "";
        do {
            opcao = JOptionPane.showOptionDialog(null,
                    "Escolha uma opção","SYstema de biblioteca",
                    0,1,
                    null,botoes,0);
            switch (opcao) {
                case 0:
                    opcaoTab = JOptionPane.showOptionDialog(null,
                            "Escolha uma opção","Cadastrar",
                            0,1,
                            null,botoesTab,0);
                    if (opcaoTab == 0){
                        GerenciadorLivros.cadastrar();
                    } else if (opcaoTab == 1){
                        GerenciadorLeitores.cadastrar();
                    } else if (opcaoTab == 2) {
                        GerenciadorBibliotecarios.cadastrar();
                    } else if (opcaoTab == 3){
                        GerenciadorReservas.Cadastrar();
                    } else if (opcaoTab == 4) {
                        GerenciadorEmprestimos.cadastrar();
                    }
                    JOptionPane.showMessageDialog(null,
                            "Registro cadastrado com sucesso");
                    break;
                case 1: opcaoTab = JOptionPane.showOptionDialog(null,
                        "Escolha uma opção","Consultar",
                        0,1,
                        null,botoesTab,0);
                    if (opcaoTab == 0) {
                        resultado = GerenciadorLivros.consultar();
                    } else if (opcaoTab == 1) {
                        resultado = GerenciadorLeitores.consultar();
                    } else if (opcaoTab == 2) {
                        resultado = GerenciadorBibliotecarios.consultar();
                    } else if (opcaoTab == 3) {
                        resultado = GerenciadorReservas.consultar();
                    } else if (opcaoTab == 4) {
                        resultado = GerenciadorEmprestimos.consultar();
                    }
                    JTextArea areaTexto = new JTextArea(10,110);
                    areaTexto.setText(resultado);
                    areaTexto.setEditable(false);
                    JScrollPane painel = new JScrollPane(areaTexto);
                    JOptionPane.showMessageDialog(null,painel);
                    break;
                case 2:
                    opcaoTab = JOptionPane.showOptionDialog(null,
                            "Escolha uma opção","Alterar",
                            0,1,
                            null,botoesTab,0);
                    if (opcaoTab == 0) {
                        resultado = GerenciadorLivros.consultar();
                        areaTexto = new JTextArea(10,60);
                        areaTexto.setText(resultado);
                        areaTexto.setEditable(false);
                        painel = new JScrollPane(areaTexto);

                        id = Integer.parseInt(JOptionPane.showInputDialog(null,
                                painel,"Digite o ID que deseja alterar",1));

                        GerenciadorLivros.alterar(id);
                    } else if (opcaoTab == 1) {
                        resultado = GerenciadorLeitores.consultar();
                        areaTexto = new JTextArea(10,60);
                        areaTexto.setText(resultado);
                        areaTexto.setEditable(false);
                        painel = new JScrollPane(areaTexto);

                        id = Integer.parseInt(JOptionPane.showInputDialog(null,
                                painel,"Digite o ID que deseja alterar",1));

                        GerenciadorLeitores.alterar(id);
                    } else if (opcaoTab == 2) {
                        resultado = GerenciadorBibliotecarios.consultar();
                        areaTexto = new JTextArea(10,60);
                        areaTexto.setText(resultado);
                        areaTexto.setEditable(false);
                        painel = new JScrollPane(areaTexto);

                        id = Integer.parseInt(JOptionPane.showInputDialog(null,
                                painel,"Digite o ID que deseja alterar",1));

                        GerenciadorBibliotecarios.alterar(id);
                    } else if (opcaoTab == 3) {
                        resultado = GerenciadorReservas.consultar();
                        areaTexto = new JTextArea(10,60);
                        areaTexto.setText(resultado);
                        areaTexto.setEditable(false);
                        painel = new JScrollPane(areaTexto);

                        id = Integer.parseInt(JOptionPane.showInputDialog(null,
                                painel,"Digite o ID que deseja alterar",1));

                        GerenciadorReservas.alterar(id);
                    } else if (opcaoTab == 4) {
                        resultado = GerenciadorEmprestimos.consultar();
                        areaTexto = new JTextArea(10, 60);
                        areaTexto.setText(resultado);
                        areaTexto.setEditable(false);
                        painel = new JScrollPane(areaTexto);

                        id = Integer.parseInt(JOptionPane.showInputDialog(null,
                                painel,"Digite o ID que deseja alterar",1));

                        GerenciadorEmprestimos.alterar(id);
                    }
                    JOptionPane.showMessageDialog(null,
                            "Registro alterado com sucesso!");
                    break;
                case 3:
                    opcaoTab = JOptionPane.showOptionDialog(null,
                            "Escolha uma opção","Excluir",
                            0,1,
                            null,botoesTab,0);
                    if (opcaoTab == 0) {
                        resultado = GerenciadorLivros.consultar();
                        areaTexto = new JTextArea(10,60);
                        areaTexto.setText(resultado);
                        areaTexto.setEditable(false);
                        painel = new JScrollPane(areaTexto);

                        id = Integer.parseInt(JOptionPane.showInputDialog(null,
                                painel,"Digite o ID que deseja excluir",1));
                        result = GerenciadorLivros.excluir(id);
                    } else if (opcaoTab == 1) {
                        resultado = GerenciadorLeitores.consultar();
                        areaTexto = new JTextArea(10,60);
                        areaTexto.setText(resultado);
                        areaTexto.setEditable(false);
                        painel = new JScrollPane(areaTexto);

                        id = Integer.parseInt(JOptionPane.showInputDialog(null,
                                painel,"Digite o ID que deseja excluir",1));
                        result = GerenciadorLeitores.excluir(id);
                    } else if (opcaoTab == 2) {
                        resultado = GerenciadorBibliotecarios.consultar();
                        areaTexto = new JTextArea(10,60);
                        areaTexto.setText(resultado);
                        areaTexto.setEditable(false);
                        painel = new JScrollPane(areaTexto);

                        id = Integer.parseInt(JOptionPane.showInputDialog(null,
                                painel,"Digite o ID que deseja excluir",1));

                        result = GerenciadorBibliotecarios.excluir(id);
                    } else if (opcaoTab == 3) {
                        resultado = GerenciadorReservas.consultar();
                        areaTexto = new JTextArea(10,60);
                        areaTexto.setText(resultado);
                        areaTexto.setEditable(false);
                        painel = new JScrollPane(areaTexto);

                        id = Integer.parseInt(JOptionPane.showInputDialog(null,
                                painel,"Digite o ID que deseja excluir"));

                        GerenciadorReservas.excluir(id);
                    } else if (opcaoTab == 4) {
                        resultado = GerenciadorEmprestimos.consultar();
                        areaTexto = new JTextArea(10,60);
                        areaTexto.setText(resultado);
                        areaTexto.setEditable(false);
                        painel = new JScrollPane(areaTexto);

                        id = Integer.parseInt(JOptionPane.showInputDialog(null,
                                painel,"Digite o ID que deseja excluir,1"));

                        GerenciadorEmprestimos.excluir(id);
                    }

                    if (result == 1) {
                        JOptionPane.showMessageDialog(null,
                                "Reistro não pode ser excluído" +
                                        " Pois está sendo utilizado em outra tabela!");
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Registro excluido com sucesos!");
                    }
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null,
                            "Tenha um bom dia, boa tarde e boa noite!");
            }
        } while (opcao !=4);

          */
    }
}
