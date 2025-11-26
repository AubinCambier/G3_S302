package labyrinthe.modele;

import java.util.Objects;

/**
 * Représente une coordonnée entière dans une grille.
 */
public class Position {
    private final int x;
    private final int y;

    /**
     * @param x abscisse
     * @param y ordonnée
     */
    public Position(int x, int y) { this.x = x; this.y = y; }

    /** @return abscisse */
    public int getX() { return x; }

    /** @return ordonnée */
    public int getY() { return y; }

    /**
     * Retourne une nouvelle position translatée.
     *
     * @param dx déplacement horizontal
     * @param dy déplacement vertical
     */
    public Position translate(int dx, int dy) { return new Position(x + dx, y + dy); }

    @Override
    public String toString() { return "(" + x + "," + y + ")"; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position)) return false;
        Position p = (Position) o;
        return p.x == x && p.y == y;
    }

    @Override
    public int hashCode() { return Objects.hash(x, y); }
}
