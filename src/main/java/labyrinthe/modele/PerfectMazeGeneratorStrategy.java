package labyrinthe.modele;

/**
 * Stratégie utilisant la génération parfaite (distance minimale).
 */
public class PerfectMazeGeneratorStrategy implements MazeGeneratorStrategy {
    /**
     * Utilise {@link PerfectMazeGenerator} pour imposer une distance minimale
     * entre l'entrée et la sortie, garantissant un chemin unique.
     */
    @Override
    public Maze generate(PlayConfig cfg) {
        int w = cfg.getWidth();
        int h = cfg.getHeight();
        int dist = (cfg.getMinDistance() != null ? cfg.getMinDistance() : Math.max(5, Math.min(w + h, 20)));
        PerfectMazeGenerator gen = new PerfectMazeGenerator();
        return gen.generate(w, h, dist);
    }
}
