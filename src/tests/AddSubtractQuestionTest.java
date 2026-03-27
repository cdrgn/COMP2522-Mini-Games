import ca.bcit.comp2522.mathgame.AddSubtractQuestion;
import org.hamcrest.CoreMatchers;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.*;

public class AddSubtractQuestionTest
{

    @Test
    public void additionCorrectAnswer()
    {
        AddSubtractQuestion question1 = new AddSubtractQuestion(10, 5, '+');
        AddSubtractQuestion question2 = new AddSubtractQuestion(20, 10, '+');

        assertTrue(question1.checkAnswer("15"), "Correct answer for addition on question1 should return true");
        assertTrue(question2.checkAnswer("30"), "Correct answer for addition on question2 should return true");
    }

    @Test
    public void additionIncorrectAnswer()
    {
        AddSubtractQuestion question1 = new AddSubtractQuestion(10, 5, '+');
        AddSubtractQuestion question2 = new AddSubtractQuestion(20, 10, '+');

        assertFalse(question1.checkAnswer("5"), "Incorrect answer for addition on question1 should return false");
        assertFalse(question2.checkAnswer("10"), "Incorrect answer for addition on question2 should return false");
    }

    @Test
    public void subtractionCorrectAnswer()
    {
        AddSubtractQuestion question1 = new AddSubtractQuestion(10, 5, '-');
        AddSubtractQuestion question2 = new AddSubtractQuestion(20, 10, '-');

        assertTrue(question1.checkAnswer("5"), "Correct answer for subtraction on question1 should return true");
        assertTrue(question2.checkAnswer("10"), "Correct answer for subtraction on question2 should return true");
    }

    @Test
    public void subtractionIncorrectAnswer()
    {
        AddSubtractQuestion question1 = new AddSubtractQuestion(10, 5, '-');
        AddSubtractQuestion question2 = new AddSubtractQuestion(20, 10, '-');

        assertFalse(question1.checkAnswer("15"), "Incorrect answer for subtraction on question1 should return false");
        assertFalse(question2.checkAnswer("30"), "Incorrect answer for subtraction on question2 should return false");
    }

    @Test
    public void checkAnswerWithNonNumericInput()
    {
        AddSubtractQuestion question1 = new AddSubtractQuestion(1, 2, '+');
        AddSubtractQuestion question2 = new AddSubtractQuestion(3, 4, '-');

        assertFalse(question1.checkAnswer("hello"), "Non-numeric input on question1 should return false");
        assertFalse(question2.checkAnswer("world"), "Non-numeric input on question2 should return false");
    }

    @Test
    public void testGetters()
    {
        AddSubtractQuestion question1 = new AddSubtractQuestion(1, 2, '+');
        AddSubtractQuestion question2 = new AddSubtractQuestion(3, 4, '-');

        assertEquals(1, question1.getFirstOperand(), "getX() for question1 should return 1");
        assertEquals(2, question1.getSecondOperand(), "getY() for question1 should return 2");
        assertEquals('+', question1.getOperator(), "getOperator() for question1 should return '+'");

        assertEquals(3, question2.getFirstOperand(), "getX() for question2 should return 3");
        assertEquals(4, question2.getSecondOperand(), "getY() for question2 should return 4");
        assertEquals('-', question2.getOperator(), "getOperator() for question2 should return '-'");
    }

    @Test
    public void testQuestionPromptFormat()
    {
        AddSubtractQuestion question1 = new AddSubtractQuestion(6, 9, '+');
        AddSubtractQuestion question2 = new AddSubtractQuestion(9, 6, '-');
        String expected1 = "What is 6 + 9 ?";
        String expected2 = "What is 9 - 6 ?";

        assertEquals(expected1, question1.getPrompt(), "Question prompt for question1 should be formatted correctly");
        assertEquals(expected2, question2.getPrompt(), "Question prompt for question2 should be formatted correctly");
    }

    @Test
    void invalidXBelowMinimumThrowsIllegalArgEx()
    {
        final IllegalArgumentException e1;
        e1 = assertThrows(IllegalArgumentException.class, () -> new AddSubtractQuestion(0, 10, '+'));
        assertThat(e1.getMessage(), CoreMatchers.equalTo("Number must be between 1 and 100"));

        final IllegalArgumentException e2;
        e2 = assertThrows(IllegalArgumentException.class, () -> new AddSubtractQuestion(-5, 10, '-'));
        assertThat(e2.getMessage(), CoreMatchers.equalTo("Number must be between 1 and 100"));
    }

    @Test
    void invalidXAboveMaximumThrowsIllegalArgEx()
    {
        final IllegalArgumentException e1;
        e1 = assertThrows(IllegalArgumentException.class, () -> new AddSubtractQuestion(101, 10, '+'));
        assertThat(e1.getMessage(), CoreMatchers.equalTo("Number must be between 1 and 100"));

        final IllegalArgumentException e2;
        e2 = assertThrows(IllegalArgumentException.class, () -> new AddSubtractQuestion(200, 10, '-'));
        assertThat(e2.getMessage(), CoreMatchers.equalTo("Number must be between 1 and 100"));
    }

    @Test
    void invalidYBelowMinimumThrowsIllegalArgEx()
    {
        final IllegalArgumentException e1;
        e1 = assertThrows(IllegalArgumentException.class, () -> new AddSubtractQuestion(10, 0, '+'));
        assertThat(e1.getMessage(), CoreMatchers.equalTo("Number must be between 1 and 100"));

        final IllegalArgumentException e2;
        e2 = assertThrows(IllegalArgumentException.class, () -> new AddSubtractQuestion(10, -5, '-'));
        assertThat(e2.getMessage(), CoreMatchers.equalTo("Number must be between 1 and 100"));
    }

    @Test
    void invalidYAboveMaximumThrowsIllegalArgEx()
    {
        final IllegalArgumentException e1;
        e1 = assertThrows(IllegalArgumentException.class, () -> new AddSubtractQuestion(10, 101, '+'));
        assertThat(e1.getMessage(), CoreMatchers.equalTo("Number must be between 1 and 100"));

        final IllegalArgumentException e2;
        e2 = assertThrows(IllegalArgumentException.class, () -> new AddSubtractQuestion(10, 200, '-'));
        assertThat(e2.getMessage(), CoreMatchers.equalTo("Number must be between 1 and 100"));
    }

    @Test
    void invalidOperatorThrowsIllegalArgEx()
    {
        final IllegalArgumentException e1;
        e1 = assertThrows(IllegalArgumentException.class, () -> new AddSubtractQuestion(5, 10, '*'));
        assertThat(e1.getMessage(), CoreMatchers.equalTo("Operator must be + or -"));

        final IllegalArgumentException e2;
        e2 = assertThrows(IllegalArgumentException.class, () -> new AddSubtractQuestion(20, 10, '/'));
        assertThat(e1.getMessage(), CoreMatchers.equalTo("Operator must be + or -"));
    }
}