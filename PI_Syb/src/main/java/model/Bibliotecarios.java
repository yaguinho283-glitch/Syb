package model;

import javax.persistence.*;

@Entity
@Table(name="bibliotecarios")
public class Bibliotecarios {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int idBibliotecario;
    private String nomeBibliotecario;
    private String foneBibliotecario;
    private String email;

    public Bibliotecarios() {
    }

    public Bibliotecarios(String email, String foneBibliotecario, String nomeBibliotecario) {
        this.email = email;
        this.foneBibliotecario = foneBibliotecario;
        this.nomeBibliotecario = nomeBibliotecario;
    }

    public int getIdBibliotecario() {
        return idBibliotecario;
    }

    public void setIdBibliotecario(int idBibliotecario) {
        this.idBibliotecario = idBibliotecario;
    }

    public String getNomeBibliotecario() {
        return nomeBibliotecario;
    }

    public void setNomeBibliotecario(String nomeBibliotecario) {
        this.nomeBibliotecario = nomeBibliotecario;
    }

    public String getFoneBibliotecario() {
        return foneBibliotecario;
    }

    public void setFoneBibliotecario(String foneBibliotecario) {
        this.foneBibliotecario = foneBibliotecario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
