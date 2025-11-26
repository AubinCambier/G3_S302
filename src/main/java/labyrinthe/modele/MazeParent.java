package labyrinthe.modele;

/**
 * Variante de {@link Maze} exposant la position de l'enfant pour le mode parent.
 */
public class MazeParent extends Maze implements MoveValidator {

    private Position enfantPosition;

    /**
     * Clone les caractéristiques d'un labyrinthe standard.
     */
    public MazeParent(Maze base) {
        super(
                base.getWidth(),
                base.getHeight(),
                base.getFreeGrid(),
                base.getEntry(),
                base.getExit()
        );
    }

    /** @return position actuelle de l'enfant */
    public Position getEnfantPosition() {
        return enfantPosition;
    }

    /** @param pos nouvelle position de l'enfant */
    public void setEnfantPosition(Position pos) {
        this.enfantPosition = pos;
    }

    @Override
    public Position getExit() {
        // Pour l’affichage, la "sortie" EST l’enfant
        return (enfantPosition != null ? enfantPosition : super.getExit());
    }
}

