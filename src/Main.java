public class Main {
    public static void main(String[] args){
        /*  challenge 1
        Personne person1 = new Personne("Nihad",22);
        Passport passport1 = new Passport(12345,"Marocaine", 2029);
        person1.assignerPasseport(passport1);
        person1.afficherInfos();
        */
        //challenge 2
 //       Cours c1 = new Cours(1 , "test 1" , "test 1");
//        Cours c2 = new Cours(2 , "test 2" , "test 2");
//        Cours c3 = new Cours(3 , "test 3" , "test 3");
//        Cours c4 = new Cours(4 , "test 4" , "test 4");
//
//        Instructeur i1 = new Instructeur(1 , "Nihad" , "Dev");

//        i1.ajouterCours(c1);
//        i1.ajouterCours(c2);
//        i1.ajouterCours(c3);
//        i1.ajouterCours(c4);
//        i1.afficherCours();

//       challenge 3
//        Etudiant e1 = new Etudiant(1,"Salma");
//        Etudiant e2 = new Etudiant(2,"Noura");
//        Etudiant e3 = new Etudiant(3,"Khadija");
//        Coure c1 = new Coure(1, "JS");
//        Coure c2 = new Coure(2, "JAVA");
//        Coure c3 = new Coure(3, "CSS");
//
//        e1.inscrire(c1);
//        e1.inscrire(c2);
//        e1.inscrire(c3);
//        e1.afficher();
//        c1.ajouterEtudiant(e1);
//        c1.ajouterEtudiant(e2);
//        c1.ajouterEtudiant(e3);
//        c1.afficher();

//        Challenge 4
//        Produit p = new Produit("phone" , 1000 , 10);
//        Produit pp = new Produit("phone" , 1000 , 10);
//        Produit ppp = new Produit("phone" , 1000 , 10);
//
//        Commande c = new Commande(1);
//
//        c.ajouterProduit(p);
//        c.ajouterProduit(pp);
//        c.ajouterProduit(ppp);
//
//        System.out.println("total: " + c.calculerTotal());
//
//        c.afficher();

//        Challenge 5

//        Voiture v = new Voiture(12345 , "Ford" , 2026);
//
//        CarteGrise c = new CarteGrise(1 , v , 2050);
//
//        v.lierCarteGrise(c);
//
//        System.out.println(v.afficher());

//        Challenge 6
        Bibliotheque b = new Bibliotheque("Nihad" );

        Livre l1 = new Livre("Scarlette Letter" , "someone1" , true);
        Livre l2 = new Livre("Animal Farm" , "someone2" , true);
        Livre l3 = new Livre("Black Cat" , "someone3" , false);

        b.ajouterLivre(l1);
        b.ajouterLivre(l2);
        b.ajouterLivre(l3);

        b.supprimerLivre();




    }
}
