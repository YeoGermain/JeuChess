/**
 * Représente la Tour (Rook) dans un jeu d'échecs.
 * La Tour peut se déplacer horizontalement ou verticalement.
 */
class Rook extends Piece {

    /**
     * Vérifie si le déplacement vers une nouvelle position est valide.
     * @param newPosition position cible du déplacement
     * @return true si le mouvement est valide, sinon false
     */
    boolean isValidMove(Position newPosition) {

        // Vérifie d'abord si la position est dans les limites de l'échiquier
        if (newPosition.row > 0 && newPosition.column > 0
                && newPosition.row <= 8 && newPosition.column <= 8) {

            // Déplacement horizontal ou vertical
            if (newPosition.column == this.position.column ||
                    newPosition.row == this.position.row) {
                return true;
            }

            return false;

        } else {
            // Position hors de l'échiquier
            return false;
        }
    }
}