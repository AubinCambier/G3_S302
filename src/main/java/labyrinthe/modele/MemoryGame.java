package labyrinthe.modele;

/**
 * Variante Memory : observation du labyrinthe pendant 15 secondes avant
 * disparition du brouillard, puis phase de recherche chronométrée.
 */
public class MemoryGame extends StandardGame {

    private static final int MEMO_TIME = 15;
    private static final int PLAY_TIME = 30;

    private boolean isMemorizing = true;
    private boolean lost = false;

    public MemoryGame(Player player, Maze maze) {
        super(player, maze);
    }

    @Override
    public String getFormattedTime() {
        int current = getElapsedSeconds();

        if (current < MEMO_TIME) {
            isMemorizing = true;
            int rest = MEMO_TIME - current;
            return "MEMORISEZ ! " + rest + "s";
        } else if (current < MEMO_TIME + PLAY_TIME) {
            isMemorizing = false;
            int rest = (MEMO_TIME + PLAY_TIME) - current;
            return "TROUVEZ LE BEBE : " + rest + "s";
        } else {
            lost = true;
            stopTimer();
            return "PERDU !";
        }
    }

    /** @return true si le joueur est encore dans la phase d'observation */
    public boolean isMemorizing() { return isMemorizing; }

    /** @return true si le joueur a dépassé le temps imparti */
    public boolean isLost() { return lost; }
}
