package labyrinthe.modele;

/**
 * Interface fonctionnelle déterminant si un déplacement est autorisé.
 */
public interface MoveValidator {
    /**
     * @param from position de départ
     * @param to   position d'arrivée envisagée
     * @return true si le mouvement peut être réalisé
     */
    boolean canMove(Position from, Position to);
}
