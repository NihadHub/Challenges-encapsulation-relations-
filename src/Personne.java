public class Personne {
    private String name;
    private int age;
    private Passport passport;

   public Personne(String name,int age){
       this.name=name;
       this.age=age;
   }
   public String getName(){
       return name;
   }
   public void setName(String name){
       this.name=name;
   }
   public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age=age;
    }
   public Passport getPassport(){
       return passport;
   }

    public void setPassport(Passport passport) {
        this.passport = passport;
    }

    public void assignerPasseport(Passport p){
       this.passport= p;
   }
    public void afficherInfos() {
        System.out.println("Personne:");
        System.out.println("Nom : " + name);
        System.out.println("Age : " + age);
}
}

