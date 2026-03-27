package ca.bcit.comp2522.mathgame;

/**
 * This class represents a room in the math game.
 * Each room has a room number, an associated question, and a status
 * that indicates whether the room has been solved.
 * @author Clinton
 * @version 2025
 */
public class Room
{
    private static final int MIN_ROOM_NUM = 1;
    private final int roomNumber;
    private final Question question;
    private boolean solved;

    /**
     * Constructor for a room with the given room number and question.
     * The room is initially marked as not solved.
     * @param roomNumber is the number identifying the room.
     * @param question is the question associated with the room.
     */
    public Room(final int roomNumber,
                final Question question)
    {
        validateRoomNumber(roomNumber);
        validateQuestion(question);
        this.roomNumber = roomNumber;
        this.question = question;
        this.solved = false;
    }

    /**
     * Getter for the room number.
     * @return the room number.
     */
    public int getRoomNumber()
    {
        return roomNumber;
    }

    /**
     * Getter for the question.
     * @return the question.
     */
    public Question getQuestion()
    {
        return question;
    }

    /**
     * Indicates whether the room has been solved.
     * @return true if the room is solved, false otherwise
     */
    public boolean isSolved()
    {
        return solved;
    }

    /**
     * Marks the room as solved.
     */
    public void markSolved()
    {
        solved = true;
    }

    /*
     * Validate the room number is positive.
     * @param roomNumber is the value to check.
     */
    private static void validateRoomNumber(final int roomNumber)
    {
        if (roomNumber < MIN_ROOM_NUM)
        {
            throw new IllegalArgumentException(
                    "Room number must be at least " + MIN_ROOM_NUM);
        }
    }

    /*
     * Validate the question exists.
     * @param question is the question to check.
     */
    private static void validateQuestion(final Question question)
    {
        if (question == null)
        {
            throw new IllegalArgumentException(
                    "Question cannot be null");
        }

    }
}
