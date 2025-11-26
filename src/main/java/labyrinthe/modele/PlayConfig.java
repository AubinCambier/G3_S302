package labyrinthe.modele;

/**
 * Valeur immutable décrivant la configuration d'une partie (taille,
 * difficulté, type de générateur, vision...).
 */
public class PlayConfig {
    /** Type de générateur attendu. */
    public enum MazeType { RANDOM, PERFECT }

    /** Monde sélectionné (1..6). */
    public final int worldIndex;
    /** Difficulté texte ("easy", "medium", "hard"). */
    public final String difficulty;
    /** Largeur du labyrinthe. */
    public final int width;
    /** Hauteur du labyrinthe. */
    public final int height;

    /** Pourcentage de murs utilisé par la génération RANDOM. */
    public final int wallPercent;

    /** Distance minimale entrée-sortie pour la génération PERFECT. */
    public final Integer minDistance;

    /** Étape/monde utilisé dans l'UI (animation des flammes). */
    public final int stageStep;
    /** Rayon de vision éventuel pour le brouillard. */
    public final Integer visionRadius;

    /** Type de générateur à utiliser. */
    public final MazeType mazeType;

    /**
     * Raccourci pour les configurations aléatoires.
     */
    public PlayConfig(int worldIndex, String difficulty, int width, int height, int wallPercent, int stageStep) {
        this(worldIndex, difficulty, width, height, MazeType.RANDOM, wallPercent, null, stageStep, null);
    }

    /** Construit une configuration complète. */
    public PlayConfig(int worldIndex, String difficulty, int width, int height, MazeType type, Integer wallPercent, Integer minDistance, int stageStep, Integer visionRadius) {
        this.worldIndex = worldIndex;
        this.difficulty = difficulty;
        this.width = width;
        this.height = height;
        this.mazeType = (type == null ? MazeType.RANDOM : type);
        this.wallPercent = wallPercent == null ? 30 : wallPercent;
        this.minDistance = minDistance;
        this.stageStep = stageStep;
        this.visionRadius = visionRadius;
    }
}

