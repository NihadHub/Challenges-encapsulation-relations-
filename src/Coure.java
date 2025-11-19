import java.util.ArrayList;
import java.util.List;
public class Coure {
    private int id;
    private String titre;
    private List<Etudiant> inscrits;

    public Coure(int id, String titre) {
        this.id = id;
        this.titre = titre;
        inscrits = new ArrayList<>();
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void ajouterEtudiant(Etudiant e){
        inscrits.add(e);
    }

    public  void afficher(){
        for(Etudiant e : inscrits){
            System.out.println(e.getId() + " " + e.getNom());
        }
    }
}
