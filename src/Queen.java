public class Queen extends Piece{
    public Queen(Position position) {
        this.position = position;
    }
    boolean isValidMove(Position newPosition) {

        // Déplacement de la tour
        if (newPosition.column == this.position.column ||
                newPosition.row == this.position.row) {
            return true;
        }

        // Déplacement du fou
        if (Math.abs(newPosition.column - this.position.column) ==
                Math.abs(newPosition.row - this.position.row)) {
            return true;
        }

        return false;
    }
}
