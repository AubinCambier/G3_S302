package labyrinthe.modele;

/**
 * Représente un labyrinthe rectangulaire et expose les opérations nécessaires
 * pour tester des déplacements dans la grille.
 */
public class Maze implements MoveValidator {
    private final int width;
    private final int height;
    private final boolean[][] free; // free[y][x] == true -> case franchissable
    private final Position entry;
    private final Position exit;

    /**
     * Construit un labyrinthe immutable.
     *
     * @param width  largeur en cases
     * @param height hauteur en cases
     * @param free   matrice indiquant les cases franchissables (dimension height x width)
     * @param entry  position de départ
     * @param exit   position d'arrivée
     */
    public Maze(int width, int height, boolean[][] free, Position entry, Position exit) {
        this.width = width;
        this.height = height;
        this.free = free;
        this.entry = entry;
        this.exit = exit;
    }

    /**
     * Vérifie si un déplacement entre deux positions est autorisé.
     *
     * @param from position de départ
     * @param to   position d'arrivée
     * @return true si {@code to} est dans les bornes et libre
     */
    public boolean canMove(Position from, Position to) {
        return isInside(to.getX(), to.getY()) && isFree(to.getX(), to.getY());
    }

    /** @return largeur du labyrinthe */
    public int getWidth() { return width; }

    /** @return hauteur du labyrinthe */
    public int getHeight() { return height; }

    /** @return position d'entrée */
    public Position getEntry() { return entry; }

    /** @return position de sortie */
    public Position getExit() { return exit; }

    /**
     * Indique si une coordonnée se trouve dans la grille.
     *
     * @param x abscisse
     * @param y ordonnée
     */
    public boolean isInside(int x, int y) { return x >= 0 && y >= 0 && x < width && y < height; }

    /**
     * Indique si une case est libre, bornes comprises.
     *
     * @param x abscisse
     * @param y ordonnée
     * @return true si la case est praticable
     */
    public boolean isFree(int x, int y) {
        if (!isInside(x, y)) return false;
        return free[y][x];
    }

    /**
     * Expose la matrice interne (utilisée par les vues parent et tests).
     * Aucun clone n'est effectué pour permettre des ajustements locaux.
     */
    public boolean[][] getFreeGrid() {
        return free;
    }

    /**
     * Modifie l'état d'une case si elle appartient à la grille.
     *
     * @param x      abscisse
     * @param y      ordonnée
     * @param value  true si la case devient libre
     */
    public void setFree(int x, int y, boolean value) {
        if (isInside(x, y)) free[y][x] = value;
    }
}
