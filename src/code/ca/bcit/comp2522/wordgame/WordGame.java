package ca.bcit.comp2522.wordgame;

import java.time.LocalDateTime;
import java.util.*;

/**
 * Represents the Word Game in which players answer a series of questions related to countries,
 * their capitals, or facts about them. This class manages the overall game flow by presenting
 * questions, receiving and evaluating user answers, and tracking performance statistics such as
 * correct first attempts, correct second attempts, and incorrect attempts.
 *
 * The game runs in rounds. In each round, a fixed number of questions are asked. The questions are
 * selected at random from a collection of countries. The type of question is also chosen at random:
 * it could be about matching a capital to a country, matching a country to its capital, or identifying
 * a country from a fact.
 *
 * After all questions are answered for a round, a summary is displayed which shows:
 * - The number of games played
 * - The number of correct answers on the first attempt
 * - The number of correct answers on the second attempt
 * - The number of incorrect answers after two attempts
 *
 * The game then checks the current performance against previously recorded scores and announces
 * whether a new high score has been achieved. Finally, the score record is appended to a score file.
 * @author Clinton
 * @version 2025
 */
public class WordGame
{
    private static final String ACCEPT = "yes";
    private static final String REJECT = "no";
    private static final int TOTAL_QUESTIONS = 10;
    private static final int QUESTION_TYPES = 3;
    private static final int FIRST_QUESTION_TYPE = 0;
    private static final int SECOND_QUESTION_TYPE = 1;
    private static final int MIN_INCREMENT = 1;
    private static final int DEFAULT_COUNT = 0;
    private static final int SINGLE_GAME = 1;
    private static final String scoreFile = "score.txt";

    /**
     * Constructs a WordGame and displays a welcome message.
     */
    public WordGame()
    {
        System.out.println("\nWelcome to Word Game!");
    }

    /**
     * Starts the game loop for the Word Game.
     * This method executes the following steps:
     * - Initializes game components such as the world model containing countries,
     *   a list of countries extracted from the world, a random number generator, and a scanner for user input.
     * - Validates that there are countries available to generate questions.
     * - For each round, increments the game count and presents a series of questions.
     * - Each question is randomly selected to be one of three types:
     *   1. Given a capital city, ask for the corresponding country.
     *   2. Given a country name, ask for its capital city.
     *   3. Given a fact about a country, ask for the country's name.
     * - For each question, the user's answer is read and compared to the correct answer.
     *   If the first answer is incorrect, the player is given a second chance.
     * - The method tracks correct answers (first and second attempts) and incorrect answers.
     * - After all questions in the round are answered, the player is asked if they wish to play another round.
     * - When the player chooses not to continue, a summary is printed showing:
     *   the total number of games played, the number of correct first attempts,
     *   correct second attempts, and incorrect attempts.
     * - Finally, a Score object is created from the recorded game statistics and the current score is checked
     *   against previous scores. An appropriate message is displayed for a new high score or if the high score
     *   was not beaten. The score record is then appended to the score file.
     */
    public void play()
    {
        final World world;
        final List<Country> countries;
        final Random random;
        final Scanner scanner;
        final Score score;
        boolean continuePlaying;
        int correctFirstAttempt;
        int correctSecondAttempt;
        int incorrect;
        int gameCount;

        world = new World();
        countries = new ArrayList<>(world.getCountries().values());
        random = new Random();
        World.validateCountries(countries);
        scanner = new Scanner(System.in);
        correctFirstAttempt = DEFAULT_COUNT;
        correctSecondAttempt = DEFAULT_COUNT;
        incorrect = DEFAULT_COUNT;
        gameCount = DEFAULT_COUNT;
        continuePlaying = true;

        while (continuePlaying)
        {
            String continueInput;

            gameCount++;
            for (int i = 0; i < TOTAL_QUESTIONS; i++)
            {
                final Country country;
                final int questionType;
                final String question;
                final String answer;
                String input;

                country = countries.get(random.nextInt(countries.size()));
                questionType = random.nextInt(QUESTION_TYPES); //0,1,2

                System.out.println("Question " + (i + MIN_INCREMENT) + ":");

                if (questionType == FIRST_QUESTION_TYPE)
                {
                    System.out.println("Capital city: " + country.getCapitalCityName());
                    question = "What country has this as its capital city?";
                    answer = country.getName();
                }
                else
                {
                    if (questionType == SECOND_QUESTION_TYPE)
                    {
                        System.out.println("Country name: " + country.getName());
                        question = "What is the capital city of this country?";
                        answer = country.getCapitalCityName();
                    }
                    else
                    {
                        final int index;
                        index = random.nextInt(country.getFacts().length);
                        System.out.println("Fact about the country: " +
                                country.getFacts()[index]);
                        question = "Which country is being described?";
                        answer = country.getName();
                    }
                }

                System.out.println(question);
                System.out.print("Your answer: ");
                input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase(answer))
                {
                    correctFirstAttempt++;
                    System.out.println("CORRECT!");
                }
                else
                {
                    System.out.println("INCORRECT! Try again.");
                    input = scanner.nextLine().trim();

                    if (input.equalsIgnoreCase(answer))
                    {
                        correctSecondAttempt++;
                        System.out.println("CORRECT!");
                    }
                    else
                    {
                        incorrect++;
                        System.out.println("INCORRECT! The answer was: " + answer);
                    }
                }
                System.out.println();
            }

            do
            {
                System.out.println("Do you want to play again? (Yes/No)");
                continueInput = scanner.nextLine().trim().toLowerCase();
                switch (continueInput)
                {
                    case ACCEPT:
                        break;
                    case REJECT:
                        continuePlaying = false;
                        break;
                    default:
                        System.out.println("Invalid choice: " + continueInput);
                }
                System.out.println();
            } while (!continueInput.equals(ACCEPT) && !continueInput.equals(REJECT));
        }

        System.out.println("Summary:");
        System.out.println(gameCount + " word game" +
                (gameCount > SINGLE_GAME ? "s" : "") + " played");
        System.out.println(correctFirstAttempt +
                " correct answers on the first attempt");
        System.out.println(correctSecondAttempt +
                " correct answers on the second attempt");
        System.out.println(incorrect +
                " incorrect answers on two attempts each");
        System.out.println();
        score = new Score(LocalDateTime.now(),
                          gameCount,
                          correctFirstAttempt,
                          correctSecondAttempt,
                          incorrect);
        checkHighScore(score);
    }

    /*
     * Checks if the current score is a new high score compared
     * to previously recorded scores.
     * It reads the scores from a file, compares the average scores,
     * and displays an appropriate message.
     * The current score is then appended to the score file.
     * @param score the Score object to check for a high score.
     */
    private static void checkHighScore(final Score score)
    {
        final List<Score> scores;
        final Optional<Score> highestScore;

        scores = Score.readScoresFromFile(scoreFile);
        highestScore = scores.stream()
                .max(Comparator.comparing(Score::getAverage));

        // only exists after one game played
        if (highestScore.isPresent())
        {
            if (score.getAverage() > highestScore.get().getAverage())
            {
                System.out.println("CONGRATULATIONS! You are the new high score with an average of " +
                        score.getAverage() + " points per game; the previous record was " +
                        highestScore.get().getAverage() + " points per game on " +
                        highestScore.get().getFormattedDateTime() + "\n");
            }
            else
            {
                System.out.println("You did not beat the high score of " +
                        highestScore.get().getAverage() + " points per game from " +
                        highestScore.get().getFormattedDateTime() + "\n");
            }
        }
        else
        {
            System.out.println("Leaderboard is empty. " +
                    "You now hold the new high score with an average of " +
                    score.getAverage() + " points per game\n");
        }

        Score.appendScoreToFile(score, scoreFile);
    }
}