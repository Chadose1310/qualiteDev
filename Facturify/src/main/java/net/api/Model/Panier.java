package net.api.Model;

import java.util.ArrayList;
import java.util.List;

public class Panier {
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
}
