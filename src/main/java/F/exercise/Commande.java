package F.exercise;

public class Commande {
    private double montantCommande;
    private Paiement moyenPaiement;

    public Commande(double montantCommande, Paiement moyenPaiement) {
        this.montantCommande = montantCommande;
        this.moyenPaiement = moyenPaiement;
    }

    public void processPayment() {
        System.out.println("--- Traitement du paiement ---");
        System.out.println("Montant de la commande: " + montantCommande + " DH");
        moyenPaiement.effectuerPaiement(montantCommande);
        System.out.println("Commande validée!\n");
    }
}
