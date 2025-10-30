package net.api.facturify.Model;

public class Vendeur {
    private caisse caisse ;

    public Vendeur (){
        this.caisse = new caisse();


    }
    public caisse getCaisse() {
        return caisse;
    }
}
