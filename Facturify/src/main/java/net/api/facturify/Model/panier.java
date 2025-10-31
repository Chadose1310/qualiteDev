package net.api.facturify.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "panier")
public class panier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_panier")
    private Long id;

    @Column(name = "id_client")
    private Long id_client;

    public panier(Long id, Long id_client) {
        this.id = id;
        this.id_client = id_client;
    }

    public panier() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId_client() {
        return id_client;
    }

    public void setId_client(Long id_client) {
        this.id_client = id_client;
    }

    /*
    List<produit> produitList =new ArrayList();
     public void addProduit(produit p){
         produitList.add(p);

     }

     public void deleteProduit(produit p){
         produitList.remove(p);
     }
     public List<produit> getProduitList(){
         return produitList;
     }
     */
}
