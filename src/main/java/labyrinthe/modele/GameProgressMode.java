package labyrinthe.modele;

/**
 * Indique quel type de progression est actif dans la session courante.
 */
public enum GameProgressMode {
    /** Mode campagne classique avec mondes/difficultés. */
    PROGRESSION,
    /** Mode Parent (père/mère). */
    PARENT,
    /** Mode Memory Game. */
    MEMORY
}
