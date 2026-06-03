/**
 * Représente le Fou (Bishop) dans un jeu d'échecs.
 * Le Fou se déplace uniquement en diagonale.
 */
class Bishop extends Piece {

    /**
     * Vérifie si le déplacement vers une nouvelle position est valide.
     *
     * Un déplacement diagonal est valide lorsque :
     * la différence entre les colonnes est égale
     * à la différence entre les lignes.
     *
     * @param newPosition position cible du déplacement
     * @return true si le mouvement est valide, sinon false
     */
    boolean isValidMove(Position newPosition) {
        //vérification que le déplacement ne dépace pas les limites de l'échiquier
        if(!super.isValidMove(newPosition)) {
            return false;
        }
        // Vérifie si le déplacement est diagonal
        if (Math.abs(newPosition.column - this.position.column) ==
                Math.abs(newPosition.row - this.position.row)) {

            return true;
        } else {
            return false;
        }
    }
}
