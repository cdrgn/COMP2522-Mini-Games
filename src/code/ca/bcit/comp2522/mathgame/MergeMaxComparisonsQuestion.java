package ca.bcit.comp2522.mathgame;

/**
 * Represents a Merge Sort maximum comparison question.
 * @author Clinton
 * @version 2025
 */
public class MergeMaxComparisonsQuestion
        extends Question
{
    private static final int MIN_NUM = 50;
    private static final int MAX_NUM = 100;
    private final int firstListLen;
    private final int secondListLen;

    /**
     * Constructor for a merge sort maximum comparison question.
     * In the form of 'Given two sorted lists with firstListLen
     * and secondListLen elements, what is the maximum number
     * of comparisons needed to merge them'.
     * @param firstListLen is the length of the first list.
     * @param secondListLen is the length of the second list.
     */
    public MergeMaxComparisonsQuestion(final int firstListLen,
                                       final int secondListLen)
    {
        validateListLength(firstListLen);
        validateListLength(secondListLen);

        super("Given two sorted lists with " + firstListLen + " and " + secondListLen +
                " elements, what is the " + "maximum number of comparisons needed to merge them?");
        this.firstListLen = firstListLen;
        this.secondListLen = secondListLen;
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
        solution = (firstListLen + secondListLen - 1);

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
     * Getter for number of elements in first sorted list.
     * @return the value of firstListLen.
     */
    public int getFirstListLen()
    {
        return firstListLen;
    }

    /**
     * Getter for number of elements in second sorted list.
     * @return the value of secondListLen.
     */
    public int getSecondListLen()
    {
        return secondListLen;
    }

    /*
     * Validates listLength is between MIN_NUM and MAX_NUM.
     * @param listLength is the value to check.
     */
    private static void validateListLength(final int listLength)
    {
        if (listLength < MIN_NUM || listLength > MAX_NUM)
        {
            throw new IllegalArgumentException(
                    "List length must be between " + MIN_NUM + " and " + MAX_NUM);
        }
    }
}
