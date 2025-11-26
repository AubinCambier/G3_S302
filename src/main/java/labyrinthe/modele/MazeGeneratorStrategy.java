package labyrinthe.modele;

/**
 * Abstraction de génération d'un labyrinthe en fonction d'une configuration de jeu.
 * Permet d'étendre de nouveaux générateurs (OCP) et d'inverser les dépendances (DIP).
 */
public interface MazeGeneratorStrategy {
    /**
     * Génère un labyrinthe à partir de la configuration fournie.
     *
     * @param cfg configuration métier (dimensions, type, vision, etc.)
     * @return labyrinthe prêt à jouer
     */
    Maze generate(PlayConfig cfg);
}

