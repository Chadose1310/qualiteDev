package net.api.facturify.Interface;

import net.api.facturify.Model.Paiement;
import net.api.facturify.Model.Panier;

public interface Client {
    public Panier getPanier();
    public Paiement getPaiement();
    public boolean isDeclared();




}
