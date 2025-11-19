import java.util.ArrayList;
import java.util.List;
public class Etudiant {
    private int id;
    private String nom;
    private List<Coure> coursSuivis;

    public Etudiant(int id, String nom) {
        this.id = id;
        this.nom = nom;
        coursSuivis =new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public  void inscrire(Coure c){
        coursSuivis.add(c);
    }

    @Override
    public String toString() {
        return "Etudiant{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", coursSuivis=" + coursSuivis +
                '}';
    }

    public  void afficher(){
        for(Coure c : coursSuivis){
            System.out.println(c.getId() + " " + c.getTitre());
        }
    }
}
