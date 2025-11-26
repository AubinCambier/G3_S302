package labyrinthe.modele;

/**
 * *PlayConfig* représente la recette d'une partie : dimensions, type de labyrinthe,
 * distance entrée→sortie, vision, monde, difficulté... Une fois construite, la config
 * est immuable et peut être passée telle quelle aux contrôleurs ou aux générateurs.
 *
 * <p>Design : on a choisi un DTO immuable pour simplifier les échanges entre vues et modèle.
 * Pour un respect plus strict d'encapsulation, on expose des getters plutôt que des champs publics.</p>
 */
public class PlayConfig {
    /** Type de générateur attendu. */
    public enum MazeType { RANDOM, PERFECT }

    /** Monde sélectionné (1..6). Influence l'étape et les presets. */
    private final int worldIndex;
    /** Difficulté texte ("easy", "medium", "hard"). */
    private final String difficulty;
    /** Largeur du labyrinthe. */
    private final int width;
    /** Hauteur du labyrinthe. */
    private final int height;

    /** Pourcentage de murs utilisé par la génération RANDOM (0..100). */
    private final int wallPercent;

    /** Distance minimale entrée→sortie (labyrinthe parfait). Null = default heuristique. */
    private final Integer minDistance;

    /** Étape/monde utilisé dans l'UI (anime les flammes, unlock features). */
    private final int stageStep;
    /** Rayon de vision utilisé par les modes brouillard (null = pas de brouillard). */
    private final Integer visionRadius;

    /** Type de générateur à utiliser. */
    private final MazeType mazeType;

    /** Raccourci pour une config RANDOM. */
    public PlayConfig(int worldIndex, String difficulty, int width, int height, int wallPercent, int stageStep) {
        this(worldIndex, difficulty, width, height, MazeType.RANDOM, wallPercent, null, stageStep, null);
    }

    /**
     * Construit une configuration complète. Les paramètres optionnels peuvent être null.
     *
     * @param stageStep étape du mode (1..6) permettant de conditionner l'UI
     * @param visionRadius rayon de vision brouillard (null = pas de fog of war)
     */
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
