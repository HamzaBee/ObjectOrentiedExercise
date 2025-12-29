package F.exercise;

abstract class Paiement {
    protected double montant;
    protected String numeroTransaction;

    public Paiement(double montant, String numeroTransaction) {
        this.montant = montant;
        this.numeroTransaction = numeroTransaction;
    }

    public abstract void effectuerPaiement(double montant);
}
