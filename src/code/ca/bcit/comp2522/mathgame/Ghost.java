package ca.bcit.comp2522.mathgame;

/**
 * This class represents a ghost that monitors wrong answers.
 * It starts at a given distance which represents the number
 * of wrong answers allowed before the ghost catches up.
 * The ghost runs in its own thread and gradually moves closer over time.
 * @author Clinton
 * @version 2025
 */
public class Ghost
        implements Runnable
{
    private static final long SLEEP_DURATION_MS = 30000L; // 30 seconds
    private static final int NO_DISTANCE = 0;
    private int distance;
    private boolean active;

    /**
     * Constructs a ghost with the specified initial distance.
     * The distance represents how many wrong answers are tolerated
     * before the ghost catches up.
     * @param initialDistance the initial distance
     *                        (number of wrong answers allowed).
     */
    public Ghost(final int initialDistance)
    {
        validateDistance(initialDistance);
        this.distance = initialDistance;
        active = true;
    }

    /**
     * Records a wrong answer by reducing the ghost's distance by one.
     * If the distance is greater than zero,
     * it prints a message indicating the ghost is getting closer.
     */
    public synchronized void wrongAnswer()
    {
        if (distance > NO_DISTANCE)
        {
            distance--;
            System.out.println("The ghost senses something wrong... " +
                    "It is getting closer! (Remaining tolerance: " + distance + ")");
        }
    }

    /**
     * Returns the current distance of the ghost.
     * The distance indicates the number of wrong
     * answers remaining before the ghost catches up.
     * @return the current distance of the ghost.
     */
    public synchronized int getDistance()
    {
        return distance;
    }

    /**
     * Stops the ghost from moving by setting its active status to false.
     */
    public void stop()
    {
        active = false;
    }

    /**
     * Runs the ghost's behavior in a separate thread.
     * The ghost sleeps for 10 seconds before moving closer
     * by reducing the distance. When the distance reaches
     * zero or below, it prints a message indicating the
     * ghost is right behind you.
     */
    @Override
    public void run()
    {
        while (active)
        {
            try
            {
                Thread.sleep(SLEEP_DURATION_MS); // sleep for 30s then execute
                synchronized (this) // lock current object
                {
                    if (distance > NO_DISTANCE)
                    {
                        distance--;
                        System.out.println("The ghost is approaching... " +
                                "(Remaining tolerance: " + distance + ")");
                    }
                }
                if (getDistance() == NO_DISTANCE)
                {
                    System.out.println("The ghost is right behind you!");
                    break;
                }
            }
            catch (final InterruptedException e)
            {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Returns whether the ghost is currently active.
     * @return true if the ghost is active; false otherwise.
     */
    public boolean isActive()
    {
        return active;
    }

    /*
     * Validate distance is positive.
     * @param distance is the value to check.
     */
    private static void validateDistance(final int distance)
    {
        if (distance < NO_DISTANCE)
        {
            throw new IllegalArgumentException(
                    "Number must be positive");
        }
    }
}
