package labyrinthe.modele;

/**
 * Mode Parent : orchestre le déplacement du parent et la logique associée
 * au bébé (variante père/mère).
 */
public class ParentGame extends GameBase {

    private final MazeParent mazeParent;
    private Position enfantPosition;
    private boolean isMotherMode = false;

    /**
     * @param maze       labyrinthe parent/child partagé
     * @param player     joueur contrôlant le parent
     * @param motherMode true pour activer la variante « mère » (bébé attiré)
     */
    public ParentGame(MazeParent maze, Player player, boolean motherMode) {
        super(player, maze);
        this.mazeParent = maze;
        this.isMotherMode = motherMode;

        // position de départ de l'enfant : la sortie du labyrinthe
        setEnfantPosition(maze.getExit());

        player.setGameFather(this);
    }

    /**
     * Variante père (enfant en déplacement aléatoire).
     */
    public ParentGame(MazeParent maze, Player player) {
        this(maze, player, false);
    }

    @Override
    public boolean isModeStandard() {
        return false;
    }

    @Override
    public boolean isModeParent() {
        return true;
    }

    @Override
    public boolean isMotherMode() {
        return isMotherMode;
    }

    /**
     * Active ou désactive la variante mère.
     */
    public void setMotherMode(boolean mode) {
        this.isMotherMode = mode;
    }

    /** @return position actuelle du bébé */
    public Position getEnfantPosition() {
        return enfantPosition;
    }

    /**
     * Synchronise la position du bébé avec le labyrinthe utilisé par les vues.
     */
    public void setEnfantPosition(Position pos) {
        this.enfantPosition = pos;
        if (getMaze() instanceof MazeParent mf) {
            mf.setEnfantPosition(pos);
        }
    }

    /**
     * Règle de déplacement :
     *  - variante mère : l'enfant cherche la case adjacente qui minimise la distance au parent ;
     *  - variante père : déplacement aléatoire comme avant.
     */
    public void moveEnfant() {
        if (enfantPosition == null) return;
        if (!(getMaze() instanceof MazeParent maze)) return;

        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        if (isMotherMode && getPlayer() != null) {
            Position parentPos = getPlayer().getPosition();
            Position best = null;
            int bestDist = Integer.MAX_VALUE;
            for (int[] d : dirs) {
                Position next = enfantPosition.translate(d[0], d[1]);
                if (!maze.canMove(enfantPosition, next)) continue;
                int dist = distanceDepuisParent(next, parentPos);
                if (dist < bestDist) {
                    bestDist = dist;
                    best = next;
                }
            }
            if (best != null) {
                setEnfantPosition(best);
            }
        } else {
            java.util.Collections.shuffle(java.util.Arrays.asList(dirs));
            for (int[] d : dirs) {
                Position next = enfantPosition.translate(d[0], d[1]);
                if (maze.canMove(enfantPosition, next)) {
                    setEnfantPosition(next);
                    break;
                }
            }
        }
    }

    /** Compare deux positions en comptant combien de cases il faut parcourir sur la grille. */
    private int distanceDepuisParent(Position a, Position b) {
        if (a == null || b == null) return Integer.MAX_VALUE;
        return Math.abs(a.getX() - b.getX()) + Math.abs(a.getY() - b.getY());
    }
}


