package labyrinthe.modele;

/**
 * Valeur immutable décrivant la configuration d'une partie (taille,
 * difficulté, type de générateur, vision...).
 */
public class PlayConfig {
    /** Type de générateur attendu. */
    public enum MazeType { RANDOM, PERFECT }

    /** Monde sélectionné (1..6). */
    private final int worldIndex;
    /** Difficulté texte ("easy", "medium", "hard"). */
    private final String difficulty;
    /** Largeur du labyrinthe. */
    private final int width;
    /** Hauteur du labyrinthe. */
    private final int height;

    /** Pourcentage de murs utilisé par la génération RANDOM. */
    private final int wallPercent;

    /** Distance minimale entrée-sortie pour la génération PERFECT. */
    private final Integer minDistance;

    /** Étape/monde utilisé dans l'UI (animation des flammes). */
    private final int stageStep;
    /** Rayon de vision éventuel pour le brouillard. */
    private final Integer visionRadius;

    /** Type de générateur à utiliser. */
    private final MazeType mazeType;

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

    public int getWorldIndex() { return worldIndex; }
    public String getDifficulty() { return difficulty; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getWallPercent() { return wallPercent; }
    public Integer getMinDistance() { return minDistance; }
    public int getStageStep() { return stageStep; }
    public Integer getVisionRadius() { return visionRadius; }
    public MazeType getMazeType() { return mazeType; }
}
