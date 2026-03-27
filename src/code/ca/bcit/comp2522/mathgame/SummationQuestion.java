package ca.bcit.comp2522.mathgame;

/**
 * Represents a summation question.
 * @author Clinton
 * @version 2025
 */
public class SummationQuestion
        extends Question
{
    private static final int MIN_UPPER_BOUND = 6;
    private static final int MAX_UPPER_BOUND = 12;
    private static final int EVEN = 2;
    private static final int MIN_NUM = 1;
    private final int totalTerms;

    /**
     * Constructor for a summation question.
     * In the form of 'What is the sum of 1 + 2 + ... + n'.
     * totalTerms is between MIN_UPPER_BOUND and MAX_UPPER_BOUND.
     * @param totalTerms is the number of term in the series.
     */
    public SummationQuestion(final int totalTerms)
    {
        validateTotalTerms(totalTerms);
        super("What is the sum of 1 + 2 + ... + " + totalTerms + " ?");
        this.totalTerms = totalTerms;
    }

    /**
     * Check if user answer is correct.
     * @param submittedAnswer is the submitted answer to check.
     * @return true if correct, false otherwise.
     */
    @Override
    public boolean checkAnswer(final String submittedAnswer)
    {
        final int solution;
        solution = totalTerms * (totalTerms + MIN_NUM) / EVEN;
        try
        {
            final int answer;
            final boolean result;

            answer = Integer.parseInt(submittedAnswer.trim());
            result = answer == solution;

            return result;
        }
        catch (final NumberFormatException e)
        {
            return false;
        }
    }

    /**
     * Getter for the total terms in the series.
     * @return the value of totalTerms.
     */
    public int getTotalTerms()
    {
        return totalTerms;
    }

    /*
     * Validates number is between MIN_UPPER_BOUND and MAX_UPPER_BOUND.
     * @param number is the value to check.
     */
    private static void validateTotalTerms(final int totalTerms)
    {
        if (totalTerms < MIN_UPPER_BOUND || totalTerms > MAX_UPPER_BOUND)
        {
            throw new IllegalArgumentException(
                    "Total terms must be between " +
                    MIN_UPPER_BOUND + " and " + MAX_UPPER_BOUND);
        }
    }
}