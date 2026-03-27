package ca.bcit.comp2522.mathgame;

/**
 * Represents a Combination question.
 * @author Clinton
 * @version 2025
 */
public class CombinationQuestion
        extends Question
{
    private static final int MIN_CHOOSE = 1;
    private static final int MAX_CHOOSE = 6;
    private static final int BASE_CASE = 1;
    private static final int INITIAL_VALUE = 1;
    private final int totalItems;
    private final int subsetItems;

    /**
     * Constructor for a combination question.
     * In the form of 'How many ways are there to choose totalItems items
     * from n subsetItems(without repetition, order doesn't matter)'.
     * @param totalItems is the total number of items.
     * @param subsetItems is the number of items to choose.
     */
    public CombinationQuestion(final int totalItems,
                               final int subsetItems)
    {
        validateCombination(totalItems, subsetItems);
        super("How many ways are there to " + "choose " + subsetItems + " items from " +
                totalItems + " items " + "(without repetition, order doesn't matter)?");
        this.totalItems = totalItems;
        this.subsetItems = subsetItems;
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

        solution = combination(totalItems, subsetItems);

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
     * Getter for the total number of items.
     * @return the value of totalItems.
     */
    public int getTotalItems()
    {
        return totalItems;
    }

    /**
     * Getter for the number of items to choose.
     * @return the value of subsetItems.
     */
    public int getSubsetItems()
    {
        return subsetItems;
    }

    /*
     * Calculate n Choose r,
     * using the multiplicative formula.
     * @param n is the total items.
     * @param r is the items to choose.
     * @return the value of n Choose r.
     */
    private int combination(final int n,
                            final int r)
    {
        int counter = INITIAL_VALUE;

        for (int i = BASE_CASE; i <= r; i++)
        {
            counter = counter * (n - r + i) / i;
        }

        return counter;
    }

    /*
     * Validate totalItems and subsetItems.
     * totalItems must be between MIN_CHOOSE and MAX_CHOOSE.
     * subsetItems must be between MIN_CHOOSE and totalItems.
     * @param totalItems is the total number of items.
     * @param subsetItems is the items to choose.
     */
    private static void validateCombination(final int totalItems,
                                            final int subsetItems)
    {
        if (totalItems < MIN_CHOOSE ||
            totalItems > MAX_CHOOSE ||
            subsetItems < MIN_CHOOSE ||
            subsetItems > MAX_CHOOSE)
        {
            throw new IllegalArgumentException(
                    "Number must be between " + MIN_CHOOSE + " and " + MAX_CHOOSE);
        }

        if (subsetItems > totalItems)
        {
            throw new IllegalArgumentException(
                    subsetItems + " must be less than or equal to " + totalItems);
        }
    }
}
