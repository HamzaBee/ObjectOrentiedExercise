package A.exercise;


public class Main {
    public static void main(String[] args) {
        // Créer un adhérent
        Adherent adherent = new Adherent("Alami", "Sara", "sara@email.com", "0612345678", 25, "43129");

        // Créer un auteur
        Auteur auteur = new Auteur("Kafka", "Frank", "frank@email.com", "0698765432", 33, "55458");

        // Créer un livre
        Livre livre = new Livre(123456789, "The Metamorphosis", auteur);

        // Afficher les informations
        System.out.println("=== Informations Adhérent ===");
        System.out.println(adherent);
        System.out.println("\n=== Informations Livre ===");
        System.out.println(livre);


    }
}