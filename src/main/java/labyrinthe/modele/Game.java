package labyrinthe.modele;

/**
 * API commune à l'ensemble des modes de jeu (standard, parent, memory...).
 * Les contrôleurs et vues ne manipulent que ce contrat.
 */
public interface Game {

        /** @return joueur associé à la partie */
        Player getPlayer();

        /** @return labyrinthe courant */
        Maze getMaze();

        /** @return indice de monde/étape utilisé pour l'affichage */
        int getStep();

        /**
         * @param step nouvelle étape (utilisée pour l'UI)
         */
        void setStep(int step);

        /** @return nombre de secondes écoulées depuis le départ */
        int getElapsedSeconds();

        /** Démarre le chronomètre et réinitialise l'état de victoire. */
        void startTimer();

        /** Arrête le chronomètre et fige le statut de victoire/défaite. */
        void stopTimer();

        /** @return true si la partie est terminée */
        boolean isFinished();

        /** @return true si le mode standard est actif */
        boolean isModeStandard();

        /** @return true pour les variantes Parent */
        boolean isModeParent();

        /** @return true si l'on joue la variante mère (enfant aimanté) */
        boolean isMotherMode();

        /** @return true lorsque la variante père est active */
        default boolean isFatherMode() { return isModeParent() && !isMotherMode(); }

        /** @return chaîne prête à afficher pour le timer */
        String getFormattedTime();

}
