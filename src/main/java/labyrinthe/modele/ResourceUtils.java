package labyrinthe.modele;

import java.net.URL;

/**
 * Utilitaire minimal pour charger les ressources du classpath.
 */
public final class ResourceUtils {

    private ResourceUtils() {}

    /**
     * Récupère l'URL ou lève une exception descriptive.
     *
     * @param path chemin absolu dans le classpath (ex: /vue/GameScreen.fxml)
     */
    public static URL must(String path) {
        URL url = ResourceUtils.class.getResource(path);
        if (url == null) throw new IllegalStateException("Ressource introuvable: " + path);
        return url;
    }
}

