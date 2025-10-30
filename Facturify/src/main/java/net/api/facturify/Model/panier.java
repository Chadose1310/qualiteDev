package net.api.facturify.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "panier")
public class panier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_panier")
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
