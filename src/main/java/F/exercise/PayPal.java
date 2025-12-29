package F.exercise;

public class PayPal extends Paiement{
    private String emailPayPal;

    public PayPal(double montant, String numeroTransaction, String emailPayPal) {
        super(montant, numeroTransaction);
        this.emailPayPal = emailPayPal;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement de " + montant + " DH via PayPal");
        System.out.println("Compte PayPal: " + emailPayPal);
        System.out.println("Transaction n°: " + numeroTransaction);
        System.out.println("Paiement PayPal effectué avec succès!");
    }
}
