package net.api.Model;

import net.api.Enum.typePaiement;

public class Paiement {
    private typePaiement type;
    private int solde;
    public Paiement(typePaiement type, int solde) {
        this.type = type;
        this.solde = solde;
    }
    public typePaiement getPaiement(){return this.type;}
    public void setPaiement(typePaiement type){this.type = type;}
    public int getSolde(){return this.solde;}
}
