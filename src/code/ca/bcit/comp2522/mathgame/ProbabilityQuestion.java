package ca.bcit.comp2522.mathgame;

import java.util.Random;

/**
 * Represents a Probability question involving two dice.
 * @author Clinton
 * @version 2025
 */
public class ProbabilityQuestion
        extends Question
{
    private static final int MIN_NUM = 1;
    private static final int MIN_DIE_SIDES = 6;
    private static final int MAX_DIE_SIDES = 12;
    private final int firstDieSides;
    private final int secondDieSides;

    /**
     * Constructor for a Probability question.
     * In the form of 'Probability of rolling a firstDieValue on a
     * firstDieSides-sided die and secondDieValue on a secondDieSides-sided die'.
     * Values firstDieValue and secondDieValue are randomized.
     * @param firstDieSides is the number of sides on first die.
     * @param secondDieSides is the number of sides on second die.
     */
    public ProbabilityQuestion(final int firstDieSides,
                               final int secondDieSides)
    {
        final Random random;
        final int firstDieValue;
        final int secondDieValue;
        final String promptStr;

        validateDieSides(firstDieSides);
        validateDieSides(secondDieSides);

        random = new Random();
        firstDieValue = random.nextInt(firstDieSides) + MIN_NUM;
        secondDieValue = random.nextInt(secondDieSides) + MIN_NUM;
        promptStr = "What is the probability of rolling a " + firstDieValue + " on a " + firstDieSides + "-sided die " + "and a " +
                secondDieValue + " on a " + secondDieSides + "-sided die? " + "(Answer as a single fraction, e.g., a/b)";
        super(promptStr);
        this.firstDieSides = firstDieSides;
        this.secondDieSides = secondDieSides;
    }

    /**
     * Check if user answer is correct.
     * Solution is always 1/(firstDieSides * secondDieSides).
     * @param submittedAnswer is the submitted answer to check.
     * @return true if correct, false otherwise.
     */
    @Override
    public boolean checkAnswer(final String submittedAnswer)
    {
        final boolean result;
        final String solution;

        solution = "1/" + (firstDieSides * secondDieSides);
        result = submittedAnswer.trim().equals(solution);

        return result;
    }

    /**
     * Getter for the number of sides for first die.
     * @return the value of firstDieSides.
     */
    public int getFirstDieSides()
    {
        return firstDieSides;
    }

    /**
     * Getter for the number of sides for second die.
     * @return the value of secondDieSides.
     */
    public int getSecondDieSides()
    {
        return secondDieSides;
    }

    /*
     * Validate numSides is between MIN_DIE_SIDES and MAX_DIE_SIDES.
     * @param numSides is the value to check.
     */
    private static void validateDieSides(final int numSides)
    {
        if (numSides < MIN_DIE_SIDES || numSides > MAX_DIE_SIDES)
        {
            throw new IllegalArgumentException(
                    "Number must be between " + MIN_DIE_SIDES + " and " + MAX_DIE_SIDES);
        }
    }
}
