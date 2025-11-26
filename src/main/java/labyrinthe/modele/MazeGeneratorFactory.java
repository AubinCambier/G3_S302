package labyrinthe.modele;

/**
 * Fabrique de stratégies de génération selon la configuration.
 * Ferme aux modifications (code inchangé) mais ouverte à l'extension en ajoutant d'autres stratégies.
 */
public final class MazeGeneratorFactory {
    private MazeGeneratorFactory() {}

    /**
     * Retourne la stratégie adaptée à la configuration fournie.
     *
     * @param cfg configuration de partie (peut être nulle)
     * @return stratégie de génération parfaite ou aléatoire
     */
    public static MazeGeneratorStrategy forConfig(PlayConfig cfg) {
        PlayConfig.MazeType type = (cfg != null ? cfg.getMazeType() : PlayConfig.MazeType.RANDOM);
        if (type == PlayConfig.MazeType.PERFECT) {
            return new PerfectMazeGeneratorStrategy();
        }
        return new RandomMazeGeneratorStrategy();
    }
}
