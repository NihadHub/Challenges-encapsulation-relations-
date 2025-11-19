public class Passport {
    private int numero;
    private String nationalite;
    private int dateExpiration;


    public Passport(int numero, String nationalite, int dateExpiration) {
        this.numero=numero;
        this.nationalite=nationalite;
        this.dateExpiration=dateExpiration;
    }

    public int getNumero(){
        return numero;
    }
    public void setNumero(int numero){
        this.numero=numero;
    }
    public String getnationalite(){
        return nationalite;
    }
    public void setnationalite(String nationalite){
        this.nationalite=nationalite;
    }
    public int getdateExpiration(){
        return dateExpiration;
    }
    public void setdateExpiration(int dateExpiration){
        this.dateExpiration=dateExpiration;
    }

    public void afficherInfo(){
        System.out.println("Les informations de passport:");
        System.out.println("numero: " + numero);
        System.out.println("nationalite: "+nationalite);
        System.out.println("dateExpiration: " + dateExpiration);
    }

}





