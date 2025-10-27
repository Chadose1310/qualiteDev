package net.api.Interface;

import net.api.Model.Paiement;
import net.api.Model.Panier;

public interface Client {
    public Panier getPanier();
    public Paiement getPaiement();
    public boolean isDeclared();




}
