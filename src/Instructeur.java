import java.util.ArrayList;
import java.util.List;
public class Instructeur {
    private int id;
    private  String nom;
    private String specialisation;
    private List<Cours> coursEnseignes;

    public Instructeur(int id, String nom, String specialisation) {
        this.id = id;
        this.nom = nom;
        this.specialisation = specialisation;
        coursEnseignes = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSpecialisation() {
        return specialisation;
    }

    public void setSpecialisation(String specialisation) {
        this.specialisation = specialisation;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
    public  void ajouterCours(Cours c){
        coursEnseignes.add(c);
    }
    public void afficherCours(){
        for (Cours c : coursEnseignes){
            System.out.println(c);
        }
    }
}
