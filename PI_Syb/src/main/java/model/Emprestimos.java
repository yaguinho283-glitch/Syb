package model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "emprestimos")
public class Emprestimos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idEmprestimo;
    private Date dataInicio;
    private Date dataDevolucao;
    private String statusLivro;
    private int idLivro;
    private int idLeitor;
    private int idBibliotecario;

    public Emprestimos() {
    }

    public Emprestimos(int idLivro, Date dataInicio, Date dataDevolucao, String statusLivro, int idLeitor, int idBibliotecario) {
        this.idLivro = idLivro;
        this.dataInicio = dataInicio;
        this.dataDevolucao = dataDevolucao;
        this.statusLivro = statusLivro;
        this.idLeitor = idLeitor;
        this.idBibliotecario = idBibliotecario;
    }

    public int getIdEmprestimo() {
        return idEmprestimo;
    }

    public void setIdEmprestimo(int idEmprestimo) {
        this.idEmprestimo = idEmprestimo;
    }

    public Date getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }

    public Date getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public String getStatusLivro() {
        return statusLivro;
    }

    public void setStatusLivro(String statusLivro) {
        this.statusLivro = statusLivro;
    }

    public int getIdLivro() {
        return idLivro;
    }

    public void setIdLivro(int idLivro) {
        this.idLivro = idLivro;
    }

    public int getIdLeitor() {
        return idLeitor;
    }

    public void setIdLeitor(int idLeitor) {
        this.idLeitor = idLeitor;
    }

    public int getIdBibliotecario() {
        return idBibliotecario;
    }

    public void setIdBibliotecario(int idBibliotecario) {
        this.idBibliotecario = idBibliotecario;
    }
}
