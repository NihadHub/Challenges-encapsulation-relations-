import java.util.ArrayList;
import java.util.List;
public class Commande {
    private int id;
    List<Produit> produits;

    public Commande(int id) {
        this.id = id;
        this.produits = new ArrayList<>();
    }

    public double calculerTotal(){
        double total = 0;
        for(Produit p : produits){
            total += p.getPrixUnitaire();
        }
        return total;
    }

    public void ajouterProduit(Produit p){
        produits.add(p);
    }
    public void  afficher(){
        for(Produit p : produits){
            System.out.println(p.getNom() + " " + p.getPrixUnitaire() + " " + p.getQuantite());
        }
    }
}
