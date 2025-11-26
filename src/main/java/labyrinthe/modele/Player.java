package labyrinthe.modele;

/**
 * Entité joueur : stocke le nom et la position courante dans un labyrinthe.
 */
public class Player {
    private final String name;
    private Position position;
    private ParentGame gameFather;

    /**
     * @param name  nom affiché
     * @param start position initiale
     */
    public Player(String name, Position start) {
        this.name = name;
        this.position = start;
    }

    /** @return partie Parent éventuelle associée au joueur */
    public ParentGame getGameFather() {
        return gameFather;
    }

    /** @param gameFather partie parent dont dépend ce joueur */
    public void setGameFather(ParentGame gameFather) {
        this.gameFather = gameFather;
    }

    /** @return nom du joueur */
    public String getName() { return name; }

    /** @return position actuelle */
    public Position getPosition() { return position; }

    /**
     * Tente de déplacer le joueur et valide le mouvement via {@link MoveValidator}.
     *
     * @param dx déplacement horizontal
     * @param dy déplacement vertical
     * @param validator règle de validation
     * @return true si le déplacement est appliqué
     */
    public boolean move(int dx, int dy, MoveValidator validator) {
        Position n = position.translate(dx, dy);
        if (validator.canMove(position, n)) {
            position = n;
            return true;
        }
        return false;
    }

}
