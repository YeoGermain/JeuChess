/**
 * Classe mère représentant une pièce d'échecs.
 * Toutes les pièces possèdent une position sur l'échiquier.
 */
class Piece {

    // Position actuelle de la pièce
    Position position;

    /**
     * Vérifie si la position demandée
     * se trouve à l'intérieur de l'échiquier.
     *
     * @param newPosition position à vérifier
     * @return true si la position est valide,
     *         false sinon
     */
    boolean isValidMove(Position newPosition) {

        // L'échiquier comporte 8 lignes et 8 colonnes
        if (newPosition.row > 0 &&
                newPosition.column > 0 &&
                newPosition.row <= 8 &&
                newPosition.column <= 8) {

            return true;
        } else {
            return false;
        }
    }
}