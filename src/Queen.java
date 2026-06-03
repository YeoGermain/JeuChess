/**
 * Représente la Reine.
 *
 * La Reine peut se déplacer :
 * - horizontalement
 * - verticalement
 * - en diagonale
 */
public class Queen extends Piece {

    /**
     * Constructeur permettant de définir
     * la position initiale de la Reine.
     *
     * @param position position de départ
     */
    public Queen(Position position) throws Exception {
        // Vérifie que la position initiale est valide
        if (super.isValidMove(position)) {
            this.position = position;
        } else {
            throw new Exception("La position n'est pas sur l'échiquier");
        }
    }

    /**
     * Vérifie si le déplacement demandé
     * est autorisé pour la Reine.
     *
     * @param newPosition position de destination
     * @return true si le déplacement est valide,
     *         false sinon
     */
    boolean isValidMove(Position newPosition) {
        //vérification que le déplacement ne dépace pas les limites de l'échiquier
        if(!super.isValidMove(newPosition)) {
            return false;
        }
        // Déplacement horizontal ou vertical
        // (même ligne ou même colonne)
        if (newPosition.column == this.position.column ||
                newPosition.row == this.position.row) {
            return true;
        }

        // Déplacement diagonal :
        // doit être égale à celle des colonnes
        if (Math.abs(newPosition.column - this.position.column) ==
                Math.abs(newPosition.row - this.position.row)) {
            return true;
        }

        // Aucun déplacement valide trouvé
        return false;
    }
}
