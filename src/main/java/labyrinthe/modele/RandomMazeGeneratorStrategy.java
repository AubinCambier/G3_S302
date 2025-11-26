package labyrinthe.modele;

/**
 * Stratégie utilisant la génération aléatoire (% de murs).
 */
public class RandomMazeGeneratorStrategy implements MazeGeneratorStrategy {
    /**
     * Configure le {@link MazeGenerator} historique pour respecter la taille
     * et le pourcentage de murs transmis.
     */
    @Override
    public Maze generate(PlayConfig cfg) {
        int w = cfg.width;
        int h = cfg.height;
        int pct = cfg.wallPercent;
        MazeGenerator gen = new MazeGenerator();
        return gen.generate(w, h, pct);
    }
}
