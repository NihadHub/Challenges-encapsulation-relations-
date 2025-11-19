import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Bibliotheque {
    private String nom;
    private List<Livre> livres;

    public Bibliotheque(String nom) {
        this.nom = nom;
        this.livres = new ArrayList<>();
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public List<Livre> getLivres() {
        return livres;
    }
    public void setLivres(List<Livre> livres) {
        this.livres = livres;
    }
    public void ajouterLivre(Livre livre){
        livres.add(livre);
    }
    public void afficherLivres(){
        int j = 1;
        for (Livre i : livres){
            System.out.println("Livre nr: " + j++ + "- Titre : " + i.getTitre() + " Auteur: " + i.getAuteur() + " vailble: " + i.isIsbn());
        }
    }

    public void supprimerLivre(){
        afficherLivres();
        int number = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez livre numero: ");
        number=scanner.nextInt();
        livres.remove((number - 1));
        System.out.println("Livre removed");
        afficherLivres();
    }
}
