import java.util.Scanner;

/*
 * Approach:
 * Store enemies in input order and track Link's hearts, potions, 
 * sword durability, defeated count, and trial result. Before each strike, 
 * check whether durability is 0; otherwise consume one durability and damage 
 * the enemy. A surviving enemy attacks Link, and reaching 0 hearts ends 
 * the trial. Even after the sword uses its last durability, a surviving 
 * enemy still gets its attack; the next attempted strike detects the broken 
 * sword. After defeating an enemy, count it and use a potion when hearts are 
 * at most half the maximum, restoring up to 20 hearts without exceeding the 
 * maximum. Stop on a terminal result or after all enemies, then print the final 
 * state.
 */

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int maxHearts = scanner.nextInt();
        int hearts = scanner.nextInt();
        int potions = scanner.nextInt();
        int swordAttack = scanner.nextInt();
        int durability = scanner.nextInt();
        int enemyCount = scanner.nextInt();
        int[] enemyHealth = new int[enemyCount];
        int[] enemyAttack = new int[enemyCount];

        for (int i = 0; i < enemyCount; i++) {
            enemyHealth[i] = scanner.nextInt();
            enemyAttack[i] = scanner.nextInt();
        }

        int defeated = 0;
        String result = "CLEARED";

        for (int i = 0; i < enemyCount && result.equals("CLEARED"); i++) {
            while (enemyHealth[i] > 0 && result.equals("CLEARED")) {
                // Check before striking; the last point of durability can still be used.
                if (durability == 0) {
                    result = "SWORD_BROKEN";
                } else {
                    durability--;
                    enemyHealth[i] -= swordAttack;
                    // A surviving enemy retaliates even after the last sword use.
                    if (enemyHealth[i] > 0) {
                        hearts -= enemyAttack[i];
                        if (hearts <= 0) {
                            hearts = 0;
                            result = "HERO_DEFEATED";
                        }
                    }
                }
            }

            if (result.equals("CLEARED")) {
                defeated++;
                // Potions are used only after defeating an enemy and only when needed.
                if (hearts <= maxHearts / 2 && potions > 0) {
                    hearts += 20;
                    if (hearts > maxHearts) {
                        hearts = maxHearts;
                    }
                    potions--;
                }
            }
        }

        System.out.println("Defeated: " + defeated);
        System.out.println("Hearts: " + hearts);
        System.out.println("Durability: " + durability);
        System.out.println("Potions: " + potions);
        System.out.println("Result: " + result);
        scanner.close();
    }
}
