package E.exercise;

public class Utilisateur {
    private String nom;
    public Utilisateur(String nom) {
        this.nom = nom;
    }
    public void emprunterObjet(Empruntable objet) {
        System.out.println(nom + " emprunte un objet:");
        objet.emprunter();
    }
}
