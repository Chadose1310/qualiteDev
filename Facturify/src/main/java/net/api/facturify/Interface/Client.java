package net.api.facturify.Interface;

import net.api.facturify.Model.facture;
import net.api.facturify.Model.panier;

import java.util.List;

public interface Client {
    public panier getPanier();
    public List<facture> getPaiement();
    public boolean isDeclared();




}
