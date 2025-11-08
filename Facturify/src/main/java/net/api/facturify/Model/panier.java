package net.api.facturify.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "panier")
public class panier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_panier")
    private Integer id;

    @Column(name = "id_client")
    private Integer idClient;

    public panier(Integer id, Integer id_client) {
        this.id = id;
        this.idClient = id_client;
    }

    public panier() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId_client() {
        return idClient;
    }

    public void setId_client(Integer id_client) {
        this.idClient = id_client;
    }

}
