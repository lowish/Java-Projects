import java.util.Scanner;

/*
 * Approach:
 * Use calculateReward to apply the formula for one quest type: MAIN adds 100 per 
 * difficulty level, SIDE adds 50, and SHRINE adds 75 plus 100 when difficulty 
 * is at least 4. Read each quest, call the method, print its reward, and add it 
 * to a running total. Print the total after all quests.
 */

public class Solution {
    static int calculateReward(String type, int difficulty, int baseReward) {
        // Choose the reward formula based on the quest type.
        if (type.equals("MAIN")) {
            return baseReward + difficulty * 100;
        } else if (type.equals("SIDE")) {
            return baseReward + difficulty * 50;
        } else {
            // SHRINE gets an extra 100 at difficulty 4 or higher.
            int bonus = difficulty >= 4 ? 100 : 0;
            return baseReward + difficulty * 75 + bonus;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int questCount = scanner.nextInt();
        int total = 0;

        for (int i = 0; i < questCount; i++) {
            String type = scanner.next();
            String name = scanner.next();
            int difficulty = scanner.nextInt();
            int baseReward = scanner.nextInt();
            int reward = calculateReward(type, difficulty, baseReward);
            total += reward;
            System.out.println(name + ": " + reward);
        }

        System.out.println("Total: " + total);
        scanner.close();
    }
}
