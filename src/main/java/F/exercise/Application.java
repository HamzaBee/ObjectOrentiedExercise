package F.exercise;

public class Application {
    public static void main(String[] args) {
        // Créer des moyens de paiement
        CarteCredit carte1 = new CarteCredit(0, "TXN001", "1234567812345678");
        PayPal paypal1 = new PayPal(0, "TXN002", "hamza@ben.com");
        CarteCredit carte2 = new CarteCredit(0, "TXN003", "8765432187654321");

        // Créer des commandes avec différents moyens de paiement
        Commande commande1 = new Commande(1500.00, carte1);
        Commande commande2 = new Commande(2750.50, paypal1);
        Commande commande3 = new Commande(899.99, carte2);

        // Traiter les paiements (polymorphisme en action)
        System.out.println("========== TRAITEMENT DES COMMANDES ==========\n");

        commande1.processPayment();
        commande2.processPayment();
        commande3.processPayment();

        System.out.println("Toutes les commandes ont été traitées avec succès!");
    }
}
