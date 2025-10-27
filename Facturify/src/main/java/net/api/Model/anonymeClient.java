package net.api.Model;

import net.api.Interface.Client;

public class anonymeClient implements Client {
    private Panier panier;
    private Paiement paiement;
    public anonymeClient(Paiement paiement) {
         panier = new Panier();
         this.paiement = paiement;

    }
    @Override
    public Panier getPanier() {
        return this.panier;
    }


    @Override
    public Paiement getPaiement() {
        return this.paiement;
    }

    @Override
    public boolean isDeclared() {
        return false;
    }
}
