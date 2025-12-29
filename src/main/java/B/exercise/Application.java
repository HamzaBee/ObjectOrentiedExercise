package B.exercise;

public class Application {
    public static void main(String[] args) {
        // Créer une voiture
        Voiture voiture = new Voiture("Mercedes C200", 350000, "Classe C", 2024);

        // Créer une moto
        Moto moto = new Moto("Yamaha R1", 120000, "Yamaha", 200);

        // Créer un avion
        Avion avion = new Avion("Boeing 747", 50000000, "Royal Air Maroc", 920);

        // Afficher et faire émettre le son de chaque véhicule
        System.out.println("=== VOITURE ===");
        voiture.afficherInformations();
        voiture.emettreSon();

        System.out.println("\n=== MOTO ===");
        moto.afficherInformations();
        moto.emettreSon();

        System.out.println("\n=== AVION ===");
        avion.afficherInformations();
        avion.emettreSon();
    }
}


