package net.api.Model;

public class Vendeur {
    private Caisse caisse ;

    public Vendeur (){
        this.caisse = new Caisse();


    }
    public Caisse getCaisse() {
        return caisse;
    }
}
