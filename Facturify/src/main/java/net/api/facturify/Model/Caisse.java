package net.api.facturify.Model;

import net.api.facturify.Interface.Client;

import java.util.ArrayList;
import java.util.List;

public class Caisse {
    private List<Produit> listProduit;
    private Client client;
    public Caisse(){
        this.listProduit = new ArrayList();

    }
    public void addClient(Client client)
    {
        this.client = client;
    }
    public void addProduitClient(List<Produit> p){
        this.listProduit.addAll(p);
    }

    public int getPrix (){
        int prix = 0;
        for (int i = 0; i < listProduit.size(); i++){
            prix += listProduit.get(i).getPrix();

        }
        return prix;
    }

    public Boolean registredPaiement(){
        if (client.getPaiement().getSolde()-getPrix()<0){
            return false;

        }
        else {
            return true;
        }

    }
    public String responseClient(){
        if (registredPaiement()){
            return "Votre paiement est payé intégralement ";
        }
        else  {
            if (registredPaiement()==false && client.isDeclared()){
                return "Votre paiement est payer partiellement mais vous êtes déclaré.Vous êtes enregistré dans la bd comme endetté envers nous";
            }
            else{
                return "Vous n'êtes pas enregistré vous ne pouvez pas payé partiellement";
            }
        }
    }
}
