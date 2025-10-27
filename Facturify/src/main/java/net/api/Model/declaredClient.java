package net.api.Model;

import net.api.Enum.typePaiement;
import net.api.Interface.Client;

public class declaredClient implements Client {
    String name;
    String email;
    Paiement paiement;
    Panier  panier;

    public declaredClient(String name, String email, Paiement paiement, Panier panier) {
        this.name = name;
        this.email = email;
        this.paiement = paiement;
        this.panier = new Panier();
    }

    @Override
    public Panier getPanier() {
        return panier;
    }

    @Override
    public Paiement getPaiement() {
        return paiement;
    }

    @Override
    public boolean isDeclared() {
        return true;
    }
}
