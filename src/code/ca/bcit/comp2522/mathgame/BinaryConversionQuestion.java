package ca.bcit.comp2522.mathgame;

/**
 * Represents a binary conversion question.
 * @author Clinton
 * @version 2025
 */
public class BinaryConversionQuestion
        extends Question
{
    private static final int MIN_INT_CONVERT = 0;
    private static final int MAX_INT_CONVERT = 15;
    private static final char BINARY_PADDING = '0';
    private final int decimalNumber;

    /**
     * Constructor for a binary conversion question.
     * In the form of 'Convert decimal number to binary'.
     * decimalNumber is between MIN_INT_CONVERT and MAX_INT_CONVERT.
     * @param decimalNumber is the number to convert.
     */
    public BinaryConversionQuestion(final int decimalNumber)
    {
        validateDecimalNum(decimalNumber);
        super("Convert the decimal number " + decimalNumber + " to a 4-digit binary number:");
        this.decimalNumber = decimalNumber;
    }

    /**
     * Check if user answer is correct.
     * @param submittedAnswer is the submitted answer to check.
     * @return true if correct, false otherwise.
     */
    @Override
    public boolean checkAnswer(final String submittedAnswer)
    {
        final boolean result;
        final String solution;

        solution = String.format("%4s", Integer.toBinaryString(decimalNumber)).
                replace(' ', BINARY_PADDING);
        result = submittedAnswer.trim().equals(solution);

        return result;
    }

    /**
     * Getter for the decimal number to convert.
     * @return the value of decimalNumber.
     */
    public int getDecimalNumber()
    {
        return decimalNumber;
    }

    /*
     * Validate number is between MIN_INT_CONVERT and MAX_INT_CONVERT.
     * @param number is the value to check.
     */
    private static void validateDecimalNum(final int decimalNumber)
    {
        if (decimalNumber < MIN_INT_CONVERT || decimalNumber > MAX_INT_CONVERT)
        {
            throw new IllegalArgumentException(
                    "Number must be between " + MIN_INT_CONVERT + " and " + MAX_INT_CONVERT);
        }
    }
}
