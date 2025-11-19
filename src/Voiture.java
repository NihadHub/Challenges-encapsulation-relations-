public class Voiture {
    private int immatriculation;
    private String marque;
    private int modele;
    private CarteGrise cart ;

    public Voiture(int immatriculation, String marque, int modele) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
    }

    public int getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(int immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getModele() {
        return modele;
    }

    public void setModele(int modele) {
        this.modele = modele;
    }

    public void lierCarteGrise(CarteGrise c){
        cart = c;
    }

    public String afficher() {
        return "immatriculation " + immatriculation + " module " + modele + " marque "+ marque + " cart Grise " + cart.getNumero()+ " " + cart.getDateEmission();
    }
}
