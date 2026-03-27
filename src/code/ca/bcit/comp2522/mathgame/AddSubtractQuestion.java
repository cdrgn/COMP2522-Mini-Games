package ca.bcit.comp2522.mathgame;

/**
 * Represents an addition or subtraction question.
 * @author Clinton
 * @version 2025
 */
public class AddSubtractQuestion
        extends Question
{
    private static final int MAX_NUM = 100;
    private static final int MIN_NUM = 1;
    private static final char ADD = '+';
    private static final char SUBTRACT = '-';
    private final int firstOperand;
    private final int secondOperand;
    private final char operator;

    /**
     * Constructor for an AddSubtractQuestion question with specified parameters.
     * In the form of 'What is firstOperand operator secondOperand?'.
     * Each operand is between MIN_NUM and MAX_NUM.
     * Operator can be either ADD or SUBTRACT.
     * @param firstOperand is the first operand.
     * @param secondOperand is the second operand.
     * @param operator is the operator.
     */
    public AddSubtractQuestion(final int firstOperand,
                               final int secondOperand,
                               final char operator)
    {
        validateOperand(firstOperand);
        validateOperand(secondOperand);
        validateOperator(operator);

        super("What is " + firstOperand + " " + operator + " " + secondOperand + " ?");
        this.firstOperand = firstOperand;
        this.secondOperand = secondOperand;
        this.operator = operator;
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

        if (operator == ADD)
        {
            solution = firstOperand + secondOperand;
        }
        else
        {
            solution = firstOperand - secondOperand;
        }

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
     * Getter for the first operand.
     * @return the value of firstOperand.
     */
    public int getFirstOperand()
    {
        return firstOperand;
    }

    /**
     * Getter for the second operand.
     * @return the value of secondOperand.
     */
    public int getSecondOperand()
    {
        return secondOperand;
    }

    /**
     * Getter the operator used in the question.
     * @return the operator character.
     */
    public char getOperator()
    {
        return operator;
    }

    /*
     * Validate operand is between NUM_MIN and NUM_MAX.
     * @param operand is the value to check.
     */
    private static void validateOperand(final int operand)
    {
        if (operand < MIN_NUM || operand > MAX_NUM)
        {
            throw new IllegalArgumentException(
                    "Operand must be between " + MIN_NUM + " and " + MAX_NUM);
        }
    }

    /*
     * Validate operator is either ADD or SUBTRACT.
     * @param operator is the operator to check.
     */
    private static void validateOperator(final char operator)
    {
        if (operator != ADD && operator != SUBTRACT)
        {
            throw new IllegalArgumentException(
                    "Operator must be " + ADD + " or " + SUBTRACT);
        }
    }
}
