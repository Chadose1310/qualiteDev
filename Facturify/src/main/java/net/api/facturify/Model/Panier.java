package net.api.facturify.Model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "panier")
public class Panier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_panier")
    private Long id;

    /*
    List<Produit> produitList =new ArrayList();
     public void addProduit(Produit p){
         produitList.add(p);

     }

     public void deleteProduit(Produit p){
         produitList.remove(p);
     }
     public List<Produit> getProduitList(){
         return produitList;
     }
     */
}
