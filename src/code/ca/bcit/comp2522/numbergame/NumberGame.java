package ca.bcit.comp2522.numbergame;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Optional;
import java.util.Random;

/**
 * NumberGame is a JavaFX application that challenges the player to place
 * 20 randomly generated numbers into a ROW * COL grid in strictly ascending order.
 * The game ends either when all numbers are successfully placed or when
 * a number breaks the ascending sequence.
 *
 * The player interacts with the grid using buttons, each representing a cell
 * on the board. The game also tracks statistics such as games played, won,
 * lost, and average numbers successfully placed.
 *
 * This class extends Application and implements a custom Game interface.
 * @author Clinton
 * @version 2025
 */
public class NumberGame
        extends Application
        implements Game
{
    private static final String BUTTON_DEFAULT_ICON = "[ ]";
    private static final int BOARD_DEFAULT_VALUE = 0;
    private static final int DEFAULT_COUNT = 0;
    private static final int SCENE_WIDTH = 600;
    private static final int SCENE_HEIGHT = 400;
    private static final int PADDING_PX = 10;
    private static final int CHILD_SPACING_PX = 10;
    private static final double FULL_COVERAGE = 100.0;
    private static final int GRID_SPACE_H_PX = 5;
    private static final int GRID_SPACE_V_PX = 5;
    private static final int TOTAL_NUMBERS = 20;
    private static final int MAX_NUM = 1000;
    private static final int MIN_NUM = 1;
    private static final int ROWS = 4;
    private static final int COLS = 5;
    private final int[][] board;
    private final Button[][] buttons;
    private final Random random;
    private Stage stage;
    private int currentNumber;
    private int numbersPlaced;
    private int totalNumbersPlaced;
    private int gamesPlayed;
    private int gamesWon;
    private int gamesLost;
    private Label label;

    /**
     * Constructs a new NumberGame instance with an empty board, button grid,
     * and zeroed statistics. Displays a welcome message in the console.
     */
    public NumberGame()
    {
        board = new int[ROWS][COLS];
        buttons = new Button[ROWS][COLS];
        random = new Random();
        numbersPlaced = DEFAULT_COUNT;
        currentNumber = DEFAULT_COUNT;
        gamesPlayed = DEFAULT_COUNT;
        gamesWon = DEFAULT_COUNT;
        gamesLost = DEFAULT_COUNT;

        totalNumbersPlaced = DEFAULT_COUNT;
        System.out.println("\nWelcome to Number Game!");
    }

    /**
     * Starts the JavaFX application by initializing the GUI, grid layout,
     * game board, and setting up button click events. Displays the main stage
     * and calls startGame to prompt the player.
     *
     * @param stage the primary window used by the application
     */
    @Override
    public void start(final Stage stage)
    {
        final Scene scene;
        final VBox root;
        final GridPane grid;

        grid = new GridPane();
        grid.setHgap(GRID_SPACE_H_PX);
        grid.setVgap(GRID_SPACE_V_PX);
        resetBoard();

        for (int c = 0; c < COLS; c++)
        {
            ColumnConstraints colConstraint;
            colConstraint = new ColumnConstraints();
            colConstraint.setPercentWidth(FULL_COVERAGE / COLS);
            grid.getColumnConstraints().add(colConstraint);
        }

        for (int r = 0; r < ROWS; r++)
        {
            RowConstraints rowConstraint = new RowConstraints();
            rowConstraint.setPercentHeight(FULL_COVERAGE / ROWS);
            grid.getRowConstraints().add(rowConstraint);
        }

        for (int r = 0; r < ROWS; r++)
        {
            for (int c = 0; c < COLS; c++)
            {
                final Button button;
                button = new Button(BUTTON_DEFAULT_ICON);
                button.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
                final int row = r;
                final int col = c;
                button.setOnAction(e -> handleButtonClick(row, col));
                buttons[r][c] = button;
                grid.add(button, c, r);
            }
        }

        label = new Label("Current Number: " + currentNumber);
        root = new VBox(CHILD_SPACING_PX, label, grid); // add 10px spacing between label and grid
        root.setAlignment(Pos.CENTER);;
        root.setPadding(new Insets(PADDING_PX)); // add 10px padding for VBox
        VBox.setVgrow(grid, Priority.ALWAYS);

        scene = new Scene(root, SCENE_WIDTH, SCENE_HEIGHT); // create scene and set dimension
        stage.setScene(scene);
        stage.setTitle("20-Number Challenge");
        this.stage = stage;
        stage.show();

        startGame();
    }

    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments, not used
     */
    public static void main(final String[] args)
    {
        launch(args);
    }

    /**
     * Starts the game by displaying an initial dialog with options to play or quit.
     */
    @Override
    public void startGame()
    {
        showDialog("Welcome to the 20-Number Challenge.\nPress Play to start, or Quit to return.");
    }

    /**
     * Resets the game board to its default state, clears all buttons,
     * resets counters, and generates a new current number.
     */
    @Override
    public void resetGame()
    {
        resetBoard();
        for (int r = 0; r < ROWS; r++)
        {
            for (int c = 0; c < COLS; c++)
            {
                buttons[r][c].setText(BUTTON_DEFAULT_ICON);
            }
        }
        numbersPlaced = DEFAULT_COUNT;
        currentNumber = random.nextInt(MAX_NUM) + MIN_NUM;
        label.setText("Current Number: " + currentNumber);
    }

    /**
     * Generates a summary of the player's performance, including games won,
     * lost, total placements, and average numbers placed per game.
     *
     * @return a formatted summary string of gameplay statistics
     */
    public String getSummary()
    {
        final String result;
        result = String.format("You won %d out of %d games and lost %d out of %d games, " +
                        "with %d successful placements, an average of %.2f per game.\n",
                gamesWon,
                gamesPlayed,
                gamesLost,
                gamesPlayed,
                totalNumbersPlaced,
                getAverageNumsPlaced());
        return result;
    }

    public double getAverageNumsPlaced()
    {
        if (gamesPlayed > DEFAULT_COUNT)
        {
            return (double) totalNumbersPlaced / gamesPlayed;
        }
        else
        {
            return DEFAULT_COUNT;
        }
    }

    /**
     * Resets the internal board array to all zeros, representing an empty state.
     */
    private void resetBoard()
    {
        for (int r = 0; r < ROWS; r++)
        {
            for (int c = 0; c < COLS; c++)
            {
                board[r][c] = BOARD_DEFAULT_VALUE;
            }
        }
    }

    /**
     * Handles the logic when a player clicks a button in the grid.
     * Places the current number, updates statistics, checks for win/loss
     * conditions, and generates the next number.
     *
     * @param row the row index of the clicked button
     * @param col the column index of the clicked button
     */
    private void handleButtonClick(final int row, final int col)
    {
        if (board[row][col] == BOARD_DEFAULT_VALUE)
        {
            board[row][col] = currentNumber;
            buttons[row][col].setText(Integer.toString(currentNumber));
            numbersPlaced++;
            totalNumbersPlaced++;
        }
        else
        {
            return;
        }

        if (!validNumbers())
        {
            gamesPlayed++;
            gamesLost++;
            showDialog("Game over!\nNumbers are no longer in ascending order.\nPress Play to restart, or Quit to return.");
            return;
        }

        if (numbersPlaced == TOTAL_NUMBERS)
        {
            gamesPlayed++;
            gamesWon++;
            showDialog("You won!\nPress Play to restart, or Quit to return.");
            return;
        }

        currentNumber = random.nextInt(MAX_NUM) + MIN_NUM;
        label.setText("Current Number: " + currentNumber);

        if (!numberCanBePlaced(currentNumber))
        {
            gamesPlayed++;
            gamesLost++;
            showDialog("Game over!\nImpossible to place: " + currentNumber + ".\nPress Play to restart, or Quit to return.");
        }

    }

    /**
     * Checks if the current sequence of placed numbers on the board is
     * in strictly ascending order from left to right, top to bottom.
     * @return true if all numbers are in valid order, false otherwise
     */
    private boolean validNumbers()
    {
        int previous;
        previous = 0;

        for (int r = 0; r < ROWS; r++)
        {
            for (int c = 0; c < COLS; c++)
            {
                final int current;
                current = board[r][c];

                if (current != BOARD_DEFAULT_VALUE)
                {
                    if (previous != BOARD_DEFAULT_VALUE && current <= previous) // if previous exists, then compare
                    {
                        return false; // invalid case
                    }
                    // current > previous; so update previous
                    previous = current;
                }
                // shift current naturally via loops
            }
        }
        return true;
    }

    /**
     * Displays a dialog box with a message and options to play again or quit.
     * If the player chooses to quit, the game summary is printed and the
     * application window is closed.
     * @param message the message to display in the dialog
     */
    private void showDialog(final String message) {
        final Alert alert;
        final ButtonType playButton;
        final ButtonType quitButton;
        Optional<ButtonType> input;

        alert = new Alert(Alert.AlertType.CONFIRMATION);
        playButton = new ButtonType("Play");
        quitButton = new ButtonType("Quit");
        alert.setTitle("20-Number Challenge");
        alert.setHeaderText(null); // hide header
        alert.setContentText(message);
        alert.getButtonTypes().setAll(playButton, quitButton);
        input = alert.showAndWait();

        if (input.isPresent() && input.get() == playButton)
        {
            resetGame();
        }
        else
        {
            final String summary;
            summary = getSummary();
            System.out.println(summary);
            stage.close();
        }
    }

    /**
     * Checks if the given number can be placed in at least one empty cell without
     * violating the ascending order requirement.
     * @param num the number to test
     * @return true if there is at least one valid placement, false otherwise.
     */
    private boolean numberCanBePlaced(int num) {
        for (int r = 0; r < ROWS; r++)
        {
            for (int c = 0; c < COLS; c++)
            {
                if (board[r][c] == BOARD_DEFAULT_VALUE)
                {
                    board[r][c] = num;
                    if (validNumbers())
                    {
                        board[r][c] = BOARD_DEFAULT_VALUE; // restore
                        return true;
                    }
                    board[r][c] = BOARD_DEFAULT_VALUE; // restore
                }
            }
        }
        return false;
    }
}
