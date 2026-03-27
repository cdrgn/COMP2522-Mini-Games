package ca.bcit.comp2522.menu;
import ca.bcit.comp2522.mathgame.MathGame;
import ca.bcit.comp2522.numbergame.NumberGame;
import ca.bcit.comp2522.wordgame.WordGame;
import javafx.application.Application;

import java.util.Scanner;

/**
 * The Main class provides a menu-driven interface for the user to choose
 * among several games. This class displays a simple textual menu that allows
 * users to select the Word Game, Number Game, or Math Game, or to quit the application.
 * Based on the user's input, the appropriate game is loaded and started.
 * The class integrates with JavaFX for launching the Number Game, while the other
 * games are run via their respective play methods.
 *
 * This class serves as the entry point for the application and directs the user to the selected game module.
 *
 * The menu system supports the following commands:
 * - WORD_GAME_TRIGGER: Launch the Word Game.
 * - NUMBER_GAME_TRIGGER: Launch the Number Game.
 * - MATH_GAME_TRIGGER: Launch the Math Game.
 * - QUIT_GAME_TRIGGER: Quit the application.
 *
 * The class is designed to be simple and clear, making it easy for users to interact with the game suite.
 * @author Clinton
 * @version 2025
 */
public class Main
{
    private static final String WORD_GAME_TRIGGER = "W";
    private static final String NUMBER_GAME_TRIGGER = "N";
    private static final String MY_GAME_TRIGGER = "M";
    private static final String QUIT_GAME_TRIGGER = "Q";

    /**
     * The main method that drives the program. It displays a menu of game choices,
     * processes user input, and launches the corresponding game. The method handles
     * user input in a loop, allowing the user to play multiple games until they
     * decide to quit.
     *
     * The menu prompt instructs users on which key to press for the Word Game,
     * Number Game, Math Game, or to exit. When a valid game trigger is selected,
     * the corresponding game instance is created and its play method is invoked.
     * For the Number Game, the JavaFX Application.launch method is used to start the game.
     * If the input is invalid, the user is notified and prompted to try again.
     *
     * The Scanner resource used for input is closed after the user chooses to quit.
     *
     * @param args the command-line arguments passed to the application;
     *             these are forwarded to the Number Game if needed.
     */
    public static void main(final String[] args)
    {
        final Scanner scanner;
        String input;

        scanner = new Scanner(System.in);
        input = null;

        do
        {
            System.out.println("Press " + WORD_GAME_TRIGGER + " to play the Word game.");
            System.out.println("Press " + NUMBER_GAME_TRIGGER + " to play the Number game.");
            System.out.println("Press " + MY_GAME_TRIGGER + " to play the Math game.");
            System.out.println("Press " + QUIT_GAME_TRIGGER + " to quit.");

            input = scanner.nextLine().trim().toUpperCase();

            switch (input)
            {
                case WORD_GAME_TRIGGER:
                    System.out.println("Loading Word Game...");
                    WordGame wordGame;
                    wordGame = new WordGame();
                    wordGame.play();
                    break;
                case NUMBER_GAME_TRIGGER:
                    System.out.println("Loading Number Game...");
                    Application.launch(NumberGame.class, args);
                    break;
                case MY_GAME_TRIGGER:
                    System.out.println("Loading Math Game...");
                    MathGame mathGame;
                    mathGame = new MathGame();
                    mathGame.play();
                    break;
                case QUIT_GAME_TRIGGER:
                    System.out.println("Quitting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice: " + input + ". Try again.");
            }
        } while (!input.equals(QUIT_GAME_TRIGGER));

        scanner.close();
    }
}
