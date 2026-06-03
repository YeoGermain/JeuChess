/**
 * Représente la Tour (Rook) dans un jeu d'échecs.
 * La Tour peut se déplacer horizontalement ou verticalement.
 */
class Rook extends Piece {

    /**
     * Vérifie si le déplacement vers une nouvelle position est valide.
     *
     * @param newPosition position cible du déplacement
     * @return true si le mouvement est valide, sinon false
     */
    boolean isValidMove(Position newPosition) {

        //vérification que le déplacement ne dépace pas les limites de l'échiquier
        if (!super.isValidMove(newPosition)) {
            return false;
        }

        // Déplacement horizontal ou vertical
        if (newPosition.column == this.position.column ||
                newPosition.row == this.position.row) {
            return true;
        }

        //Autre type de déplacement
        return false;
    }
}