package D.exercise;

public class Application {
    public static void main(String[] args) {
        // Créer un cercle
        Cercle cercle = new Cercle("Cercle 1", 5.0);

        // Créer un rectangle
        Rectangle rectangle = new Rectangle("Rectangle 1", 10.0, 6.0);

        // Créer un triangle
        Triangle triangle = new Triangle("Triangle 1", 3.0, 4.0, 5.0);

        // Afficher les details de chaque figure
        cercle.afficherDetails();
        System.out.println();

        rectangle.afficherDetails();
        System.out.println();

        triangle.afficherDetails();
    }
}
