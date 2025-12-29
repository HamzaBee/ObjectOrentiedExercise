package E.exercise;

public class Application {
    public static void main(String[] args) {
        // Créer livres
        Livre livre1 = new Livre("The Gay Science", "Friedrich Nietzsche");
        Livre livre2 = new Livre("The Myth of Sisyphus", "Albert Camus");

        // Créer DVDs
        DVD dvd1 = new DVD("Interstellar", "Christopher Nolan");
        DVD dvd2 = new DVD("Solaris", "Andrei Tarkovsky");

        // Créer utilisateurs
        Utilisateur user1 = new Utilisateur("Mohammed");
        Utilisateur user2 = new Utilisateur("Amina");

        // Emprunts
        System.out.println("=== EMPRUNTS ===");
        user1.emprunterObjet(livre1);
        user2.emprunterObjet(dvd1);
        user1.emprunterObjet(livre2);

        System.out.println("\n=== TENTATIVE D'EMPRUNT D'UN OBJET DÉJÀ EMPRUNTÉ ===");
        user2.emprunterObjet(livre1);

        System.out.println("\n=== RETOURS ===");
        livre1.retourner();
        dvd1.retourner();

        System.out.println("\n=== NOUVEL EMPRUNT APRÈS RETOUR ===");
        user2.emprunterObjet(livre1);
    }
}
