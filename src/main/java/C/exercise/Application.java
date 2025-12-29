package C.exercise;

public class Application {
    public static void main(String[] args) {
        // Créer un ingénieur
        Ingenieur ingenieur = new Ingenieur("Bennani", "Ahmed", "ahmed@company.com",
                "0661234567", 10000, "Développement Web");

        // Créer un manager
        Manager manager = new Manager("Alaoui", "Fatima", "fatima@company.com",
                "0662345678", 15000, "Ressources Humaines");

        // Afficher les informations
        System.out.println("=== INGÉNIEUR ===");
        ingenieur.afficherInformations();

        System.out.println("\n=== MANAGER ===");
        manager.afficherInformations();
    }

}
