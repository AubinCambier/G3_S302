package labyrinthe.modele;

/**
 * Mode de jeu classique : simple wrapper autour de {@link GameBase}.
 */
public class StandardGame extends GameBase {

    /**
     * @param player joueur contrôlé
     * @param maze   labyrinthe associé
     */
    public StandardGame(Player player, Maze maze) {
        super(player, maze);
    }

    @Override
    public boolean isModeStandard() {
        return true;
    }

    @Override
    public boolean isModeParent() {
        return false;
    }

    @Override
    public boolean isMotherMode() {
        return false;
    }
}
