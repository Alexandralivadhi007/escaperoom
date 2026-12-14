import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

// Natasha - Player Tracking & Treasure
// This file works alongside Levels.java (Lexi) and intro.java (Julia).
// Levels calls Julia's askRiddle() to unlock each level, then calls
// these methods to track progress. Julia's five riddles match Lexi's
// five rooms. After the last riddle in The Treasure Room, the
// treasure chest challenge below runs.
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
        System.out.println("Look back carefully! Use the numbers on your collected clues, in the order you found them:");
        System.out.print("Enter the 4-digit code: ");
        String code = input.nextLine().trim();

        while (!code.equals("7391")) {
            System.out.println("That code did not open the chest. Check your clues and try again.");
            System.out.print("Enter the 4-digit code: ");
            code = input.nextLine().trim();
        }

        System.out.println("The chest opens! You found the hidden treasure!");
        showTreasureOpening();
    }

    // Animated treasure chest opening with colored confetti.
    // The same 9 lines are redrawn for every frame, so the chest
    // stays in one place while the lid opens and confetti pops out.
    public void showTreasureOpening() {
        String[][] confetti = {
            {"", "                *", ""},
            {"          *           .", "        .        *", "                *"},
            {"     *      .      *      .", "   .      *      .      *", "          *      .      *"},
            {"   .    *    .    *    .    *", "      .    *    .    *    .", "  *     .    *     .    *     ."},
            {"      .    *    .    *    .", "  *     .    *     .    *     *", "    .     *     .     *     ."}
        };

        System.out.println();

        for (int i = 0; i < 16; i++) {
            String[] frame = new String[9];

            if (i < 3) {
                frame[0] = "";
                frame[1] = "";
                frame[2] = "";
                frame[3] = "         ____________";
                frame[4] = "        |____________|";
                frame[8] = "        The lock clicks...";
            } else if (i < 6) {
                frame[0] = confetti[i - 3][0];
                frame[1] = confetti[i - 3][1];
                frame[2] = confetti[i - 3][2];
                frame[3] = "        /____________/";
                frame[4] = "        |____________|";
                frame[8] = "             Opening...";
            } else {
                frame[0] = confetti[2 + ((i - 6) % 3)][0];
                frame[1] = confetti[2 + ((i - 6) % 3)][1];
                frame[2] = confetti[2 + ((i - 6) % 3)][2];
                frame[3] = "         \\____________/";
                frame[4] = "        |  $  $  $  $  |";
                frame[8] = "          * CONFETTI! *";
            }

            frame[5] = "        |    ______    |";
            frame[6] = "        |   | [()] |   |";
            frame[7] = "        |___|______|___|";

            drawFrame(frame, i > 0);

            try {
                Thread.sleep(i < 6 ? 260 : 170);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println();
    }

    // Draw one frame. For every frame after the first, move the
    // cursor back up 9 lines and erase each line before redrawing,
    // so the animation plays in place instead of scrolling.
    private void drawFrame(String[] frame, boolean redraw) {
        if (redraw) {
            System.out.print("\u001B[9A");
        }
        for (String line : frame) {
            System.out.print("\u001B[2K\r" + colorConfetti(line) + "\n");
        }
        System.out.flush();
    }

    // Give each confetti piece (*, ., +) the next color in the list:
    // red, yellow, green, cyan, magenta. \u001B[0m resets the color.
    private String colorConfetti(String line) {
        String[] colors = {
            "\u001B[31m", "\u001B[33m", "\u001B[32m",
            "\u001B[36m", "\u001B[35m"
        };
        StringBuilder result = new StringBuilder();
        int colorIndex = 0;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '*' || c == '.' || c == '+') {
                result.append(colors[colorIndex % colors.length]);
                result.append(c);
                result.append("\u001B[0m");
                colorIndex++;
            } else {
                result.append(c);
            }
        }
        return result.toString();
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