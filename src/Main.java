public class Main {

    public static void main(String[] args) {

        // Création de la position initiale de la Reine
        Position queenPosition = new Position(1, 5);

        // Création de la Reine à cette position
        Queen queen = new Queen(queenPosition);

        // Position que l'on souhaite atteindre
        Position testPosition = new Position(3, 7);

        // Vérification du déplacement
        if (queen.isValidMove(testPosition)) {
            System.out.println("Yes, I can move there.");
        } else {
            System.out.println("Nope, can't do!");
        }
    }
}
