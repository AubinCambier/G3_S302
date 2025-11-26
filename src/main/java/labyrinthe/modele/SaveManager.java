package labyrinthe.modele;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Gère la lecture/écriture des fichiers de sauvegarde JSON dans le dossier utilisateur.
 */
public class SaveManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private final Path saveDir;
    private final int worldCount;
    private final int slotCount;

    public SaveManager() {
        this(".maze_sae_saves", 6, 5);
    }

    /**
     * @param directoryName sous-répertoire stockant les fichiers
     * @param worldCount    nombre de mondes actuellement supportés
     * @param slotCount     nombre de slots disponibles
     */
    public SaveManager(String directoryName, int worldCount, int slotCount) {
        String base = System.getProperty("user.home");
        this.saveDir = Path.of(base, directoryName);
        this.worldCount = worldCount;
        this.slotCount = slotCount;
        try { Files.createDirectories(saveDir); } catch (IOException ignored) {}
    }

    /** @return nombre de mondes connus (utilisé pour initialiser une sauvegarde). */
    public int getWorldCount() { return worldCount; }

    /** @return nombre de slots supportés. */
    public int getSlotCount() { return slotCount; }

    /** Charge le slot demandé si le fichier existe. */
    public Optional<Save> loadSlot(int slot) {
        try {
            Path f = saveDir.resolve("slot" + slot + ".json");
            if (!Files.exists(f)) return Optional.empty();
            String json = Files.readString(f, StandardCharsets.UTF_8);
            Save s = GSON.fromJson(json, Save.class);
            return Optional.ofNullable(s);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    /** Sérialise la sauvegarde vers le slot donné. */
    public void saveSlot(int slot, Save save) throws IOException {
        Path f = saveDir.resolve("slot" + slot + ".json");
        String json = GSON.toJson(save);
        Files.writeString(f, json, StandardCharsets.UTF_8);
    }

    /** Supprime le fichier associé à un slot. */
    public void deleteSlot(int slot) throws IOException {
        Path f = saveDir.resolve("slot" + slot + ".json");
        if (Files.exists(f)) Files.delete(f);
    }

    /** Crée une nouvelle sauvegarde en mémoire avec un identifiant unique. */
    public Save createNewSave(String name) {
        String id = UUID.randomUUID().toString();
        return new Save(id, name, worldCount);
    }
}

