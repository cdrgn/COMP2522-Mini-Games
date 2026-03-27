package ca.bcit.comp2522.mathgame;

import java.util.Random;

/**
 * This class is responsible for generating different types of question objects
 * based on a given room number. Each room corresponds to a distinct category
 * of math questions, such as addition/subtraction, multiplication/division,
 * logarithm, summation, binary conversion, probability, combination, permutation,
 * and merge comparisons.
 *
 * The class uses a random number generator to produce values within specified
 * ranges for each type of question.
 * @author Clinton
 * @version 2025
 */
public class QuestionFactory
{
    private static final int ROOM_ADD_SUBTRACT = 1;
    private static final int ROOM_MULTIPLY_DIVIDE = 2;
    private static final int ROOM_LOGARITHM = 3;
    private static final int ROOM_SUMMATION = 4;
    private static final int ROOM_BINARY_CONVERSION = 5;
    private static final int ROOM_PROBABILITY = 6;
    private static final int ROOM_COMBINATION = 7;
    private static final int ROOM_PERMUTATION = 8;
    private static final int ROOM_MERGE_MAX = 9;
    private static final int ROOM_MERGE_MIN = 10;
    private static final char ADD = '+';
    private static final char SUB = '-';
    private static final char MUL = '*';
    private static final char DIV = '/';
    private static final int MIN_LOWER_BOUND = 1;
    private static final int ADD_SUB_RANGE = 100;
    private static final int MUL_DIV_RANGE = 12;
    private static final int NO_REMAINDER = 0;
    private static final int EXP_RANGE = 12;
    private static final int BINARY_BASE = 2;
    private static final int SUMMATION_RANGE = 7;
    private static final int SUMMATION_LOWER_BOUND = 6;
    private static final int DEC_NUM_RANGE = 16;
    private static final int DIE_SIDES_RANGE = 7;
    private static final int DIE_LOWER_BOUND = 6;
    private static final int COMBINATION_RANGE = 6;
    private static final int PERMUTATION_RANGE = 6;
    private static final int MAX_COMPARE_MERGE_RANGE = 51;
    private static final int MAX_COMPARE_MERGE_LOWER_BOUND = 50;
    private static final int MIN_COMPARE_MERGE_RANGE = 901;
    private static final int MIN_COMPARE_MERGE_LOWER_BOUND = 100;
    private static final Random random;

    static
    {
        random = new Random();
    }

    /**
     * This method creates and returns a question object based on the provided room number.
     * The room number determines the type of question generated as described below:
     *
     * ROOM_ADD_SUBTRACT: addition/subtraction question.
     * Two numbers are randomly selected from MIN_LOWER_BOUND to ADD_SUB_RANGE.
     * Addition/Subtraction operand randomly applied.
     *
     * ROOM_MULTIPLY_DIVIDE: multiplication/division question.
     * Two numbers are randomly selected from MIN_LOWER_BOUND to MUL_DIV_RANGE.
     * Multiplication/Division operand applied randomly.
     * For division, if the chosen numbers do not divide evenly,
     * the numerator is adjusted to ensure divisibility.
     *
     * ROOM_LOGARITHM: logarithm question.
     * A random exponent is chosen between 0 (inclusive) and EXP_RANGE (exclusive)
     * and the question involves finding the logarithm of a number computed
     * as BINARY_BASE raised to that exponent.
     *
     * ROOM_SUMMATION: summation question.
     * A random upper limit is chosen from SUMMATION_LOWER_BOUND (inclusive)
     * to (SUMMATION_LOWER_BOUND + SUMMATION_RANGE) exclusive,
     * and the question requires summing numbers up to that limit.
     *
     * ROOM_BINARY_CONVERSION: binary conversion question.
     * A number is randomly selected from 0 (inclusive)
     * to DEC_NUM_RANGE (exclusive), and the question
     * involves converting it from decimal to binary.
     *
     * ROOM_PROBABILITY: probability question.
     * Two dice are used with a random number of sides,
     * where each die has a number of sides ranging from
     * DIE_LOWER_BOUND inclusive to
     * (DIE_LOWER_BOUND + DIE_SIDES_RANGE) exclusive.
     *
     * ROOM_COMBINATION: combination question.
     * This question is based on the concept of "totalItems choose subsetItems", where
     * subsetItems is randomly chosen from MIN_LOWER_BOUND to COMBINATION_RANGE.
     * The total items totalItems is fixed to COMBINATION_RANGE.
     *
     * ROOM_PERMUTATION: permutation question.
     * This question is based on the concept of "totalItems permutation subsetItems", where
     * subsetItems is randomly chosen from MIN_LOWER_BOUND to PERMUTATION_RANGE.
     * The total items totalItems is fixed to PERMUTATION_RANGE.
     *
     * ROOM_MERGE_MAX: merge maximum comparisons question.
     * Two list sizes are randomly selected: each size is chosen from
     * MAX_COMPARE_MERGE_LOWER_BOUND inclusive to
     * (MAX_COMPARE_MERGE_LOWER_BOUND + MAX_COMPARE_MERGE_RANGE) exclusive.
     *
     * ROOM_MERGE_MIN: merge minimum comparisons question.
     * Two list sizes are randomly selected: each size is chosen from
     * MIN_LOWER_BOUND inclusive to
     * (MIN_COMPARE_MERGE_RANGE + MIN_COMPARE_MERGE_LOWER_BOUND) exclusive.
     *
     * @param roomNumber the room number that determines the
     *                   type of question to generate.
     * @return a question object corresponding to the room number,
     * or null if the room number is invalid.
     */
    public static Question createQuestion(final int roomNumber)
    {
        switch (roomNumber)
        {
            case ROOM_ADD_SUBTRACT:
                final int firstAddSubOperand;
                final int secondAddSubOperand;
                final char addSubOperand;

                firstAddSubOperand = random.nextInt(ADD_SUB_RANGE) + MIN_LOWER_BOUND;
                secondAddSubOperand = random.nextInt(ADD_SUB_RANGE) + MIN_LOWER_BOUND;
                if (random.nextBoolean())
                {
                    addSubOperand = ADD;
                }
                else
                {
                    addSubOperand = SUB;
                }

                return new AddSubtractQuestion(firstAddSubOperand, secondAddSubOperand, addSubOperand);
            case ROOM_MULTIPLY_DIVIDE:
                int firstMulDivOperand;
                final int secondMulDivOperand;
                final char mulDivOperand;

                firstMulDivOperand = random.nextInt(MUL_DIV_RANGE) + MIN_LOWER_BOUND;
                secondMulDivOperand = random.nextInt(MUL_DIV_RANGE) + MIN_LOWER_BOUND;

                if (random.nextBoolean())
                {
                    mulDivOperand = MUL;
                }
                else
                {
                    mulDivOperand = DIV;
                }

                if (mulDivOperand == DIV &&
                    firstMulDivOperand % secondMulDivOperand != NO_REMAINDER)
                {
                    firstMulDivOperand = (random.nextInt(MUL_DIV_RANGE) + MIN_LOWER_BOUND) * secondMulDivOperand;
                    return new MultiplyDivideQuestion(firstMulDivOperand, secondMulDivOperand, mulDivOperand);
                }

                return new MultiplyDivideQuestion(firstMulDivOperand, secondMulDivOperand, mulDivOperand);
            case ROOM_LOGARITHM:
                final int exponent;
                final int logArg;
                exponent = random.nextInt(EXP_RANGE);
                logArg = (int) Math.pow(BINARY_BASE, exponent);

                return new LogarithmQuestion(logArg);
            case ROOM_SUMMATION:
                final int totalTerms;
                totalTerms = random.nextInt(SUMMATION_RANGE) + SUMMATION_LOWER_BOUND;

                return new SummationQuestion(totalTerms);
            case ROOM_BINARY_CONVERSION:
                final int decimalNumber;

                decimalNumber = random.nextInt(DEC_NUM_RANGE);

                return new BinaryConversionQuestion(decimalNumber);
            case ROOM_PROBABILITY:
                final int dieXSides;
                final int dieYSides;

                dieXSides = random.nextInt(DIE_SIDES_RANGE) + DIE_LOWER_BOUND;
                dieYSides = random.nextInt(DIE_SIDES_RANGE) + DIE_LOWER_BOUND;

                return new ProbabilityQuestion(dieXSides, dieYSides);
            case ROOM_COMBINATION:
                final int combTotalItems;
                final int combSubsetItems;

                combTotalItems = COMBINATION_RANGE;
                combSubsetItems = random.nextInt(COMBINATION_RANGE) + MIN_LOWER_BOUND;

                return new CombinationQuestion(combTotalItems, combSubsetItems);
            case ROOM_PERMUTATION:
                final int permTotalItems;
                final int permSubsetItems;

                permTotalItems = PERMUTATION_RANGE;
                permSubsetItems = random.nextInt(PERMUTATION_RANGE) + MIN_LOWER_BOUND;

                return new PermutationQuestion(permTotalItems, permSubsetItems);
            case ROOM_MERGE_MAX:
                final int mergeMaxFirstListLen;
                final int mergeMaxSecondListLen;

                mergeMaxFirstListLen = random.nextInt(MAX_COMPARE_MERGE_RANGE) + MAX_COMPARE_MERGE_LOWER_BOUND;
                mergeMaxSecondListLen = random.nextInt(MAX_COMPARE_MERGE_RANGE) + MAX_COMPARE_MERGE_LOWER_BOUND;

                return new MergeMaxComparisonsQuestion(mergeMaxFirstListLen, mergeMaxSecondListLen);
            case ROOM_MERGE_MIN:
                final int mergeMinFirstListLen;
                final int mergeMinSecondListLen;

                mergeMinFirstListLen = random.nextInt(MIN_COMPARE_MERGE_RANGE) + MIN_COMPARE_MERGE_LOWER_BOUND;
                mergeMinSecondListLen = random.nextInt(MIN_COMPARE_MERGE_RANGE) + MIN_COMPARE_MERGE_LOWER_BOUND;

                return new MergeMinComparisonsQuestion(mergeMinFirstListLen, mergeMinSecondListLen);
            default:
                return null;
        }
    }
}