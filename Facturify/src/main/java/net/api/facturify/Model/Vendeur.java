package net.api.facturify.Model;

public class Vendeur {
    private Caisse caisse ;

    public Vendeur (){
        this.caisse = new Caisse();


    }
    public Caisse getCaisse() {
        return caisse;
    }
}
