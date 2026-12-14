import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

// JUnit tests for Lexi's Levels class.
public class LevelsTest {

    @Test
    void levelsHoldFiveRoomsInOrder() {
        Levels game = new Levels();
        ArrayList<String> levels = game.getLevels();

        assertEquals(5, levels.size());
        assertEquals("The Locked Room", levels.get(0));
        assertEquals("The Secret Library", levels.get(1));
        assertEquals("The Hidden Tunnel", levels.get(2));
        assertEquals("The Mystery Chamber", levels.get(3));
        assertEquals("The Treasure Room", levels.get(4));
    }
}
