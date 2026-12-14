import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Scanner;

import org.junit.jupiter.api.Test;

// JUnit tests for Julia's intro class (HashMap riddles and answers).
public class IntroTest {

    @Test
    void hashMapsHoldFiveRiddlesAndAnswers() {
        new intro();

        assertEquals(5, intro.riddles.size());
        assertEquals(5, intro.answers.size());
        assertEquals("Keyboard", intro.answers.get(1));
        assertEquals("Computer Code", intro.answers.get(2));
        assertEquals("Binary", intro.answers.get(3));
        assertEquals("Stack", intro.answers.get(4));
        assertEquals("The Heap", intro.answers.get(5));
        assertTrue(intro.riddles.get(4).contains("Last-In First-Out"));
    }

    @Test
    void askRiddleRepeatsUntilCorrectAnswer() {
        intro gameIntro = new intro();
        Scanner input = new Scanner("mouse\n  keyboard  \n");

        // Wrong answer first, then the correct answer with spaces and
        // different capitalization. The method returns only when the
        // correct answer is entered.
        gameIntro.askRiddle(1, input);

        assertTrue(!input.hasNextLine());
    }

    @Test
    void askRiddleAcceptsEachLevelAnswer() {
        intro gameIntro = new intro();
        String[] answers = {"Keyboard", "Computer Code", "Binary", "Stack", "The Heap"};

        for (int level = 1; level <= 5; level++) {
            Scanner input = new Scanner(answers[level - 1] + "\n");
            gameIntro.askRiddle(level, input);
            assertTrue(!input.hasNextLine());
        }
    }
}
