package ca.bcit.comp2522.mathgame;

/**
 * Represents a Permutation question.
 * @author Clinton
 * @version 2025
 */
public class PermutationQuestion
        extends Question
{
    private static final int MAX_PERM = 6;
    private static final int MIN_PERM = 1;
    private static final int INITIAL_VALUE = 1;
    private final int totalItems;
    private final int subsetItems;

    /**
     * Constructor for a permutation question.
     * In the form of 'How many ways are there to arrange subsetItems
     * items from totalItems items (without repetition, order matters)'.
     * @param totalItems is the total number of items.
     * @param subsetItems is the number of items to arrange.
     */
    public PermutationQuestion(final int totalItems,
                               final int subsetItems)
    {
        validatePermutation(totalItems, subsetItems);
        super("How many ways are there to arrange " + subsetItems + " items out " +
                "of " + totalItems + " items (without repetition, order matters)?");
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

        solution = permutation(totalItems, subsetItems);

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
     * Getter for the number of items to arrange.
     * @return the value of subsetItems.
     */
    public int getSubsetItems()
    {
        return subsetItems;
    }

    /*
     * Calculate n Permutation r.
     * @param n is the total items.
     * @param r is the items to arrange.
     * @return the value of n Permutation r.
     */
    private int permutation(final int n, final int r)
    {
        int counter = INITIAL_VALUE;

        for (int i = 0; i < r; i++)
        {
            counter *= (n - i);
        }

        return counter;
    }

    /*
     * Validate totalItems and subsetItems.
     * totalItems must be between MIN_PERM and MAX_PERM.
     * subsetItems must be between MIN_PERM and totalItems.
     * @param totalItems is the total number of items.
     * @param subsetItems is the items to choose.
     */
    private static void validatePermutation(final int totalItems,
                                            final int subsetItems)
    {
        if (totalItems < MIN_PERM ||
            totalItems > MAX_PERM ||
            subsetItems < MIN_PERM ||
            subsetItems > MAX_PERM)
        {
            throw new IllegalArgumentException(
                    "Number must be between " + MIN_PERM + " and " + MAX_PERM);
        }

        if (subsetItems > totalItems)
        {
            throw new IllegalArgumentException(
                    subsetItems + " must be less than or equal to " + totalItems);
        }
    }
}