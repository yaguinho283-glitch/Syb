package model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "leitores")
public class Leitores {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idLeitor;
    private String nomeLeitor;
    private String foneLeitor;
    private String emailLeitor;
    private String cpf;
    private Date dataNascimento;
    private Date dataCadastro;
    private String endereco;

    public Leitores() {
    }

    public Leitores(String nomeLeitor, String foneLeitor, String emailLeitor, String cpf, Date dataNascimento, Date dataCadastro, String endereco) {
        this.nomeLeitor = nomeLeitor;
        this.foneLeitor = foneLeitor;
        this.emailLeitor = emailLeitor;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.dataCadastro = dataCadastro;
        this.endereco = endereco;
    }

    public int getIdLeitor() {
        return idLeitor;
    }

    public void setIdLeitor(int idLeitor) {
        this.idLeitor = idLeitor;
    }

    public String getNomeLeitor() {
        return nomeLeitor;
    }

    public void setNomeLeitor(String nomeLeitor) {
        this.nomeLeitor = nomeLeitor;
    }

    public String getFoneLeitor() {
        return foneLeitor;
    }

    public void setFoneLeitor(String foneLeitor) {
        this.foneLeitor = foneLeitor;
    }

    public String getEmailLeitor() {
        return emailLeitor;
    }

    public void setEmailLeitor(String emailLeitor) {
        this.emailLeitor = emailLeitor;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Date getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
