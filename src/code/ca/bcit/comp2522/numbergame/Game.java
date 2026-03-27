package ca.bcit.comp2522.numbergame;

/**
 * The Game interface defines the basic structure for a game lifecycle.
 * Any class that implements this interface must provide behavior to
 * start and reset the game.
 *
 * This interface is intended to promote consistent structure across
 * different types of games or game states.
 * @author Clinton
 * @version 2025
 */
interface Game {

    /**
     * Starts the game. This method should contain the logic required
     * to initialize or launch the game session.
     */
    void startGame();

    /**
     * Resets the game state. This method should clear or reinitialize
     * any data or components required to restart the game from the beginning.
     */
    void resetGame();
}
