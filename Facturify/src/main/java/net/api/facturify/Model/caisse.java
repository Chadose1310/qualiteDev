package net.api.facturify.Model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "caisse")
public class caisse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_caisse")
    private Long idCaisse;

    @JoinColumn(name = "id_client")
    private Long idClient;

    @OneToMany (mappedBy = "caisse")
    public List<caisseProduit> caisseProduit;

    public caisse(Long idCaisse, Long idClient) {
        this.idCaisse = idCaisse;
        this.idClient = idClient;
    }

    public caisse() {
    }

    public Long getIdCaisse() {
        return idCaisse;
    }

    public void setIdCaisse(Long idCaisse) {
        this.idCaisse = idCaisse;
    }

    public Long getIdClient() {
        return idClient;
    }

    public void setIdClient(Long idClient) {
        this.idClient = idClient;
    }

    /*
    private List<produit> listProduit;
    private Client client;
    public caisse(){
        this.listProduit = new ArrayList();
    }

    public void addClient(Client client)
    {
        this.client = client;
    }
    public void addProduitClient(List<produit> p){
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
    */
}
