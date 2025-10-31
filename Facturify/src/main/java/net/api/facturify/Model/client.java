package net.api.facturify.Model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "client")
public class client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_client")
    private Integer id;

    @Column(name = "nom")
    private String nom;

    @Column(name = "siret")
    private String siret;

    public client(Integer id, String nom, String siret) {
        this.id = id;
        this.nom = nom;
        this.siret = siret;
    }

    public client() {

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

}
