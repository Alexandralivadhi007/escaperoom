import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

// JUnit tests for Natasha's PlayerTracking class.
public class PlayerTrackingTest {

    @Test
    void trackingPushesVisitedLevelsOntoStack() {
        PlayerTracking tracking = new PlayerTracking();

        tracking.trackPlayerProgress("The Locked Room", 0);
        tracking.trackPlayerProgress("The Secret Library", 1);

        assertEquals(2, tracking.getVisitedLevels().size());
        assertEquals("The Secret Library", tracking.getVisitedLevels().peek());
        assertEquals("The Locked Room", tracking.getCompletedLevels().get(0));
        assertEquals("The Secret Library", tracking.getCompletedLevels().get(1));
    }

    @Test
    void cluesAreCollectedInLevelOrder() {
        PlayerTracking tracking = new PlayerTracking();

        tracking.trackPlayerProgress("The Locked Room", 0);
        tracking.trackPlayerProgress("The Secret Library", 1);
        tracking.trackPlayerProgress("The Hidden Tunnel", 2);
        tracking.trackPlayerProgress("The Mystery Chamber", 3);

        assertEquals(4, tracking.getCollectedClues().size());
        assertEquals("Brass Key - engraved with 7", tracking.getCollectedClues().get(0));
        assertEquals("Old Map - marked with 3", tracking.getCollectedClues().get(1));
        assertEquals("Silver Coin - stamped with 9", tracking.getCollectedClues().get(2));
        assertEquals("Golden Key - engraved with 1", tracking.getCollectedClues().get(3));
    }

    @Test
    void treasureRoomGivesNoClue() {
        PlayerTracking tracking = new PlayerTracking();

        tracking.trackPlayerProgress("The Treasure Room", 4);

        assertEquals(1, tracking.getCompletedLevels().size());
        assertTrue(tracking.getCollectedClues().isEmpty());
        assertEquals("The Treasure Room", tracking.getVisitedLevels().peek());
    }

    @Test
    void treasureHintsComeOutOfQueueInOrder() {
        PlayerTracking tracking = new PlayerTracking();

        assertEquals(4, tracking.getTreasureHints().size());
        assertEquals("Use the clue numbers in the order you collected them.",
                tracking.nextTreasureHint());
        assertEquals("The Brass Key was first, so the code starts with 7.",
                tracking.nextTreasureHint());
        assertEquals("The Golden Key was last, so the code ends with 1.",
                tracking.nextTreasureHint());
        assertEquals("The middle digits are 3 and 9, from the Old Map and Silver Coin.",
                tracking.nextTreasureHint());
        assertNull(tracking.nextTreasureHint());
        assertTrue(tracking.getTreasureHints().isEmpty());
    }

    @Test
    void treasureCodeCheckAcceptsOnlyCorrectCode() {
        PlayerTracking tracking = new PlayerTracking();

        assertTrue(tracking.isTreasureCodeCorrect("7391"));
        assertTrue(tracking.isTreasureCodeCorrect("  7391  "));
        assertFalse(tracking.isTreasureCodeCorrect("0000"));
        assertFalse(tracking.isTreasureCodeCorrect("739"));
        assertFalse(tracking.isTreasureCodeCorrect(""));
        assertFalse(tracking.isTreasureCodeCorrect(null));
    }
}
