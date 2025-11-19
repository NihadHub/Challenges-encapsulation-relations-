public class CarteGrise {
    private int numero;
    private Voiture proprietaire;
    private int dateEmission;

    public CarteGrise(int numero, Voiture proprietaire, int dateEmission) {
        this.numero = numero;
        this.proprietaire = proprietaire;
        this.dateEmission = dateEmission;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Voiture getProprietaire() {
        return proprietaire;
    }

    public void setProprietaire(Voiture proprietaire) {
        this.proprietaire = proprietaire;
    }

    public int getDateEmission() {
        return dateEmission;
    }

    public void setDateEmission(int dateEmission) {
        this.dateEmission = dateEmission;
    }

    @Override
    public String toString() {
        return "CarteGrise{" +
                "numero=" + numero +
                ", proprietaire=" + proprietaire +
                ", dateEmission=" + dateEmission +
                '}';
    }
}
