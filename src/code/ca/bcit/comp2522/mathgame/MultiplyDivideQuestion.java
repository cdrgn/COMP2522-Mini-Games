package ca.bcit.comp2522.mathgame;

/**
 * Represents a multiplication or division question.
 * @author Clinton
 * @version 2025
 */
public class MultiplyDivideQuestion
        extends Question
{
    private static final int MAX_NUM = 12;
    private static final int MIN_NUM = 1;
    private static final int NO_REMAINDER = 0;
    private static final char MUL = '*';
    private static final char DIV = '/';
    private final int firstOperand;
    private final int secondOperand;
    private final char operator;

    /**
     * Constructor for a multiplication or division question with specified parameters.
     * In the form of 'What is firstOperand operator secondOperand'.
     * For multiplication, each operand can be between MIN_NUM and MAX_NUM.
     * For division, numerator firstOperand can be from MIN_NUM to MAX_NUM * MAX_NUM,
     * and divisor secondOperand can be between MIN_NUM and MAX_NUM.
     * Operator can be either MUL or DIV.
     * @param firstOperand is the first operand.
     * @param secondOperand is the second operand.
     * @param operator is the operator.
     */
    public MultiplyDivideQuestion(final int firstOperand,
                                  final int secondOperand,
                                  final char operator)
    {
        validateMultiplyDivide(firstOperand, secondOperand, operator);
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
        final int correct;
        if (operator == MUL)
        {
            correct = firstOperand * secondOperand;
        }
        else
        {
            correct = firstOperand / secondOperand;
        }
        try
        {
            final int answer;
            final boolean result;

            answer = Integer.parseInt(submittedAnswer.trim());
            result = answer == correct;

            return result;
        }
        catch (final NumberFormatException e)
        {
            return false;
        }
    }

    /**
     * Returns the first operand.
     * @return the value of firstOperand.
     */
    public int getFirstOperand()
    {
        return firstOperand;
    }

    /**
     * Returns the second operand.
     * @return the value of secondOperand.
     */
    public int getSecondOperand()
    {
        return secondOperand;
    }

    /**
     * Returns the operator used in the question.
     * @return the value of operator.
     */
    public char getOperator()
    {
        return operator;
    }

    /*
     * Validates the operands and operator.
     * For multiplication, both operands must be between MIN_NUM and MAX_NUM.
     * For division, the numerator firstOperand must be between MIN_NUM and (MAX_NUM * MAX_NUM),
     * and the denominator secondOperator must be between MIN_NUM and MAX_NUM,
     * and the numbers are divisible.
     * @param firstOperand is the first operand.
     * @param secondOperand is the second operand.
     * @param operator is the operator, must be either MUL or DIV.
     */
    private static void validateMultiplyDivide(final int firstOperand,
                                               final int secondOperand,
                                               final char operator)
    {
        if (operator == MUL)
        {
            if (firstOperand < MIN_NUM ||
                firstOperand > MAX_NUM ||
                secondOperand < MIN_NUM ||
                secondOperand > MAX_NUM)
            {
                throw new IllegalArgumentException(
                        "Number must be between " + MIN_NUM + " and " + MAX_NUM);
            }
        }
        else if (operator == DIV)
        {
            if (firstOperand < MIN_NUM ||
                firstOperand >  (MAX_NUM * MAX_NUM) ||
                secondOperand < MIN_NUM ||
                secondOperand > MAX_NUM ||
                firstOperand % secondOperand != NO_REMAINDER)
            {
                throw new IllegalArgumentException(
                        "Invalid numbers");
            }
        }
        else
        {
            throw new IllegalArgumentException(
                    "Operator must be " + MUL + " or " + DIV);
        }
    }
}