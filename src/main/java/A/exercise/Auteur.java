package A.exercise;

public class Auteur extends  Personne {

        private String numAuteur;

        public Auteur(String nom, String prenom, String email, String tel, int age, String numAuteur) {
            super(nom, prenom, email, tel, age);
            this.numAuteur = numAuteur;
        }

        @Override
        public String toString() {
            return super.toString() + ", Numéro Auteur: " + numAuteur;
        }

}
