import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

// Player Tracking & Treasure
// This file works alongside Levels.java (Lexi) and intro.java (Julia).
// Levels calls Julia's askRiddle() to unlock each level, then calls these methods to track progress. Julia's five riddles match Lexi's five rooms. After the last riddle in The Treasure Room, the treasure chest challenge below runs.
public class PlayerTracking {

    private Stack<String> visitedLevels = new Stack<>();
    private ArrayList<String> completedLevels = new ArrayList<>();
    private ArrayList<String> collectedClues = new ArrayList<>();
    private ArrayList<String> levelClues = new ArrayList<>();

    public PlayerTracking() {
        // One clue is collected in each of the first four levels.
        // The numbers on the clues make the code for the final challenge.
        levelClues.add("Brass Key - engraved with 7");
        levelClues.add("Old Map - marked with 3");
        levelClues.add("Silver Coin - stamped with 9");
        levelClues.add("Golden Key - engraved with 1");
    }

    // Track previously visited levels with a Stack, and track
    // completed levels and collected clues with ArrayLists.
    public void trackPlayerProgress(String levelName, int levelIndex) {
        visitedLevels.push(levelName);
        completedLevels.add(levelName);

        if (levelIndex < levelClues.size()) {
            String clue = levelClues.get(levelIndex);
            collectedClues.add(clue);
            System.out.println("You collected a clue: " + clue);
        }

        System.out.println("Completed levels: " + completedLevels);
        System.out.println("Collected clues: " + collectedClues);
        System.out.println("Previously visited levels (Stack): " + visitedLevels);
        System.out.println("Most recent level visited: " + visitedLevels.peek());
        System.out.println();
    }

    // Final treasure challenge. The player must enter the 4-digit code
    // made from the numbers on the collected clues, in the order the
    // clues were collected.
    public void finalTreasureChallenge(Scanner input) {
        System.out.println("Final Treasure Challenge!");
        System.out.println("The treasure chest is locked with a 4-digit code.");
        System.out.println("Use the numbers on your collected clues, in the order you found them:");
        for (String clue : collectedClues) {
            System.out.println("- " + clue);
        }
        System.out.print("Enter the 4-digit code: ");
        String code = input.nextLine().trim();

        while (!code.equals("7391")) {
            System.out.println("That code did not open the chest. Check your clues and try again.");
            System.out.print("Enter the 4-digit code: ");
            code = input.nextLine().trim();
        }

        System.out.println("The chest opens! You found the hidden treasure!");
    }

    // Show the player's final progress at the end of the game.
    public void showPlayerProgress() {
        System.out.println("Player Progress");
        System.out.println("Completed levels: " + completedLevels);
        System.out.println("Collected clues: " + collectedClues);
        System.out.println("Previously visited levels (Stack): " + visitedLevels);
        if (!visitedLevels.isEmpty()) {
            System.out.println("Last level visited: " + visitedLevels.peek());
        }
    }

    public Stack<String> getVisitedLevels() {
        return visitedLevels;
    }

    public ArrayList<String> getCompletedLevels() {
        return completedLevels;
    }

    public ArrayList<String> getCollectedClues() {
        return collectedClues;
    }
}