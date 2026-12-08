import java.util.Scanner;

/*
 * Approach:
 * Read the current hearts, maximum hearts, and command count. 
 * Process each command in order, subtracting for DAMAGE and adding for HEAL. 
 * After each update, clamp current hearts to the range from 0 
 * through the maximum. Continue processing even at 0 hearts because a 
 * later HEAL can restore them, then print the final current and 
 * maximum hearts.
 */

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int currentHearts = scanner.nextInt();
        int maxHearts = scanner.nextInt();
        int commandCount = scanner.nextInt();

        for (int i = 0; i < commandCount; i++) {
            String command = scanner.next();
            int amount = scanner.nextInt();

            // Clamp each update so the current hearts remain within valid bounds.
            if (command.equals("DAMAGE")) {
                currentHearts -= amount;
                if (currentHearts < 0) {
                    currentHearts = 0;
                }
            } else {
                currentHearts += amount;
                if (currentHearts > maxHearts) {
                    currentHearts = maxHearts;
                }
            }
        }

        System.out.println("Hearts: " + currentHearts + "/" + maxHearts);
        scanner.close();
    }
}
