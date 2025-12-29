package F.exercise;



public class CarteCredit extends Paiement {
    private String numeroCarte;

    public CarteCredit(double montant, String numeroTransaction, String numeroCarte) {
        super(montant, numeroTransaction);
        this.numeroCarte = numeroCarte;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement de " + montant + " DH par Carte de Crédit");
        System.out.println("Numéro de carte: **** **** **** " + numeroCarte.substring(numeroCarte.length() - 4));
        System.out.println("Transaction n°: " + numeroTransaction);
        System.out.println("Paiement effectué avec succès!");
    }
}
