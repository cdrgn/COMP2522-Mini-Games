package ca.bcit.comp2522.mathgame;

/**
 * Represents an abstract question in the math game.
 * This class encapsulates a question prompt and defines
 * a contract for checking a submitted answer.
 * Subclasses must provide a concrete implementation of the checkAnswer method,
 * which compares a submitted answer to the correct solution for the question.
 *
 * The prompt provided during construction is validated to ensure it is not null or blank.
 * This class serves as the base for various types of questions in the game.
 * @author Clinton
 * @version 2025
 */
public abstract class Question
{
    private final String prompt;

    /**
     * Constructor for a question.
     * Creates a question with the given prompt.
     * @param prompt is the question to display.
     */
    public Question(final String prompt)
    {
        validate(prompt);
        this.prompt = prompt;
    }

    /**
     * Getter for the prompt.
     * @return the value of the prompt.
     */
    public String getPrompt()
    {
        return prompt;
    }

    /**
     * Checks whether the submitted answer is correct.
     * This abstract method must be implemented by subclasses that generate the solution
     * and evaluate the answer provided by the player.
     * @param submittedAnswer the answer provided by the player
     * @return true if the submitted answer matches the solution; false otherwise
     */
    public abstract boolean checkAnswer(final String submittedAnswer);

    /*
     * Validates the prompt. Ensures it is not null or blank.
     * @param prompt is the value to check.
     */
    private static void validate(final String prompt)
    {
        if (prompt == null || prompt.isEmpty())
        {
            throw new IllegalArgumentException(
                    "Prompt cannot be null or empty");
        }
    }
}