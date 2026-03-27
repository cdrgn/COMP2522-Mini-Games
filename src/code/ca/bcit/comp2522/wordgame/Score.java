package ca.bcit.comp2522.wordgame;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static java.nio.file.StandardOpenOption.APPEND;
import static java.nio.file.StandardOpenOption.CREATE;

/**
 * Represents a score record for the word game.
 * This class captures the details of a game session including the time
 * the score was recorded, the number of games played, correct answers
 * on the first and second attempts, and the number of incorrect attempts.
 * It calculates the total score based on weighted points for first and
 * second attempts and provides functionality to append score records
 * to a file as well as read them back.
 *
 * The score is computed as follows:
 *   total score = (first attempt points * number of correct first attempts)
 *                 + (second attempt points * number of correct second attempts)
 *
 * The class uses a fixed date and time format ("yyyy-MM-dd HH:mm:ss") for
 * recording score timestamps. It includes methods to validate inputs such
 * as the game count and date-time, ensuring that invalid data does not corrupt
 * the score records.
 * @author Clinton
 * @version 2025
 */
public class Score
{
    private static final int FIRST_ATTEMPT_PTS = 2;
    private static final int SECOND_ATTEMPT_PTS = 1;
    private static final int DEFAULT_COUNT = 0;
    private static final DateTimeFormatter DATE_TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final LocalDateTime currentTime;
    private final String formattedDateTime;
    private final int gameCount;
    private final int correctFirstAttempt;
    private final int correctSecondAttempt;
    private final int incorrect;
    private final int score;

    /**
     * Constructs a Score object with the specified game performance metrics.
     * A score includes the specified time the score was created, number of
     * games played, number of correct first attempts on questions,
     * number of correct second attempts on questions,
     * and number of incorrect attempts on questions.
     * The total score is calculated based on the
     * first and second attempt points.
     * @param currentTime is the time when the score is recorded.
     * @param gameCount is the number of games played.
     * @param correctFirstAttempt is the number of correct first attempts.
     * @param correctSecondAttempt is the number of correct second attempts.
     * @param incorrect is the number of incorrect attempts.
     */
    public Score(final LocalDateTime currentTime,
                 final int gameCount,
                 final int correctFirstAttempt,
                 final int correctSecondAttempt,
                 final int incorrect)
    {
        validateDateTime(currentTime);
        validateCount(gameCount);
        validateCount(correctFirstAttempt);
        validateCount(correctSecondAttempt);
        validateCount(incorrect);

        this.currentTime = currentTime;
        this.formattedDateTime = currentTime.format(DATE_TIME_FORMAT);
        this.gameCount = gameCount;
        this.correctFirstAttempt = correctFirstAttempt;
        this.correctSecondAttempt = correctSecondAttempt;
        this.incorrect = incorrect;
        this.score = (FIRST_ATTEMPT_PTS * correctFirstAttempt) +
                     (SECOND_ATTEMPT_PTS * correctSecondAttempt);
    }

    /**
     * Appends a score string to the specified score file.
     * The method retrieves the current date and time, formats it, and
     * writes the result along with the provided score string to the file.
     * @param scoreStr the score string to append.
     * @param scoreFile the file where the score string is appended.
     */
    public static void appendScoreToFile(final String scoreStr,
                                         final String scoreFile) {
        final LocalDateTime currentTime;
        final String formattedDateTime;
        final String result;
        final Path path;

        currentTime = LocalDateTime.now();
        formattedDateTime = currentTime.format(DATE_TIME_FORMAT);
        result = "Date and Time: " + formattedDateTime + "\n" +
                scoreStr;
        path = Paths.get(scoreFile);

        try
        {
            Files.write(path, List.of(result), CREATE, APPEND);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Appends a score object to the specified score file.
     * The score object is converted to a string and then written to the file.
     * @param score the Score object to append.
     * @param scoreFile the file where the score is appended.
     */
    public static void appendScoreToFile(final Score score,
                                         final String scoreFile)
    {
        final Path path;
        path = Paths.get(scoreFile);

        try
        {
            Files.write(path,
                    List.of(score.toString()),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        }
        catch (final IOException e)
        {
            e.printStackTrace();
        }
    }

    /**
     * Reads score entries from the specified score file.
     * @param scoreFile the file path from which the scores are read.
     * @return a list of Score objects read from the file.
     */
    public static List<Score> readScoresFromFile(final String scoreFile)
    {
        final List<Score> scores;
        final Path path;
        path = Paths.get(scoreFile);
        scores = new ArrayList<>();

        if (Files.notExists(path))
        {
            try
            {
                Files.createFile(path);
            }
            catch (final IOException e)
            {
                e.printStackTrace();
            }
        }

        try (final BufferedReader reader = Files.newBufferedReader(path))
        {
            String line;
            while ((line = reader.readLine()) != null)
            {
                if (line.isEmpty())
                {
                    continue;
                }

                final LocalDateTime currentTime;
                final int gameCount;
                final int correctFirstAttempt;
                final int correctSecondAttempt;
                final int incorrect;
                final Score currentScore;

                final String currentTimeString;
                final String gameCountString;
                final String correctFirstAttemptString;
                final String correctSecondAttemptString;
                final String incorrectString;

                currentTimeString = line.
                        substring("Date and Time: ".length()).trim();
                currentTime =
                        LocalDateTime.parse(currentTimeString, DATE_TIME_FORMAT);

                gameCountString = reader.readLine().
                        substring("Games Played: ".length()).trim();
                gameCount = Integer.parseInt(gameCountString);

                correctFirstAttemptString = reader.readLine().
                        substring("Correct First Attempts: ".length()).trim();
                correctFirstAttempt = Integer.parseInt(correctFirstAttemptString);

                correctSecondAttemptString = reader.readLine().
                        substring("Correct Second Attempts: ".length()).trim();
                correctSecondAttempt = Integer.parseInt(correctSecondAttemptString);

                incorrectString = reader.readLine().
                        substring("Incorrect Attempts: ".length()).trim();
                incorrect = Integer.parseInt(incorrectString);

                // consume the line about Score: total points
                reader.readLine();

                currentScore = new Score(currentTime,
                                         gameCount,
                                         correctFirstAttempt,
                                         correctSecondAttempt,
                                         incorrect);
                scores.add(currentScore);
            }
        }
        catch (final IOException e)
        {
            e.printStackTrace();
        }

        return scores;
    }

    /**
     * Gets the current score.
     * @return the current score.
     */
    public int getScore()
    {
        return score;
    }

    /**
     * Calculates the average score per game.
     * @return the average score per game.
     */
    public double getAverage()
    {
        return score / (double) gameCount;
    }

    /**
     * Gets the time when the score was recorded.
     * @return the time when the score was recorded.
     */
    public LocalDateTime getCurrentTime()
    {
        return currentTime;
    }

    /**
     * Gets the formatted date and time.
     * @return the formatted date and time.
     */
    public String getFormattedDateTime()
    {
        return formattedDateTime;
    }

    /**
     * Gets the number of games played.
     * @return the number of games played.
     */
    public int getGameCount()
    {
        return gameCount;
    }

    /**
     * Gets the number of question with correct first attempts.
     * @return the number of correct first attempts.
     */
    public int getCorrectFirstAttempt()
    {
        return correctFirstAttempt;
    }

    /**
     * Gets the number of questions with correct second attempts.
     * @return the number of correct second attempts.
     */
    public int getCorrectSecondAttempt()
    {
        return correctSecondAttempt;
    }

    /**
     * Gets the number of incorrect attempts.
     * @return the number of incorrect attempts.
     */
    public int getIncorrect()
    {
        return incorrect;
    }

    /**
     * Converts a Score object to a string.
     * @return a string representation of the Score.
     */
    @Override
    public String toString()
    {
        final String result;
        result = "Date and Time: " + formattedDateTime + "\n" +
                "Games Played: " + gameCount + "\n" +
                "Correct First Attempts: " + correctFirstAttempt +"\n" +
                "Correct Second Attempts: " + correctSecondAttempt + "\n" +
                "Incorrect Attempts: " + incorrect + "\n" +
                "Score: " + score + " points\n";

        return result;
    }

    /*
     * Validates that the given date and time is not null and not in the future.
     * @param dateTime the date and time to validate.
     */
    private static void validateDateTime(final LocalDateTime dateTime)
    {
        if (dateTime == null ||
            dateTime.isAfter(LocalDateTime.now()))
        {
            throw new IllegalArgumentException(
                    "Date and time cannot be null or in the future");
        }
    }

    /*
     * Validates that the given count is not negative.
     * @param count the count to validate.
     */
    private static void validateCount(final int count)
    {
        if (count < DEFAULT_COUNT)
        {
            throw new IllegalArgumentException(
                    "Count cannot be negative");
        }
    }
}


