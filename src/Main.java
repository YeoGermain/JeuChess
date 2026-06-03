public class Main {

    public static void main(String[] args) {
        try {
            // Création de la position initiale de la Reine
            Position queenPosition = new Position(1, 9);

            // Création de la Reine à cette position
            // Une exception sera levée si la position initiale
            // est située hors de l'échiquier.
            Queen queen = new Queen(queenPosition);

            // Position que l'on souhaite atteindre
            Position testPosition = new Position(3, 7);

            // Vérification du déplacement
            if (queen.isValidMove(testPosition)) {
                System.out.println("Yes, I can move there.");
            } else {
                System.out.println("Nope, can't do!");
            }
        } catch (Exception exeption) {
            // Affiche le message d'erreur généré
            // lors de la création de la Reine
            System.out.println(exeption.getMessage());
        }
    }
}
