package ca.bcit.comp2522.mathgame;

/**
 * Represents a logarithm question with a base of BINARY_BASE.
 * @author Clinton
 * @version 2025
 */
public class LogarithmQuestion
        extends Question
{
    private static final int BINARY_BASE = 2;
    private static final int MAX_EXP = 11;
    private static final int MIN_EXP = 0;
    private final int logArg;

    /**
     * Constructor for a logarithm question.
     * In the form of 'What is log₂(logArg)?' where logArg should be
     * BINARY_BASE raised to some power.
     * @param logArg is the value to compute the base-BINARY_BASE logarithm.
     */
    public LogarithmQuestion(final int logArg)
    {
        validateLogArg(logArg);
        super("What is log₂(" + logArg + ")?");
        this.logArg = logArg;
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

        solution = (int) (Math.log(logArg) / Math.log(BINARY_BASE));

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
     * Getter for the number which the logarithm is computed.
     * @return the value of logArg.
     */
    public int getLogArg()
    {
        return logArg;
    }

    /*
     * Validate given logArg is between BINARY_BASE^MIN_EXP and
     * BINARY_BASE^MAX_EXP.
     * @param logArg is the value to check.
     */
    private static void validateLogArg(final int logArg)
    {
        final int exponent;

        exponent = (int) (Math.log(logArg) / Math.log(BINARY_BASE));

        if (exponent < MIN_EXP || exponent > MAX_EXP)
        {
            throw new IllegalArgumentException(
                    "Exponent must be between " + MIN_EXP + " and " + MAX_EXP);
        }
    }
}
