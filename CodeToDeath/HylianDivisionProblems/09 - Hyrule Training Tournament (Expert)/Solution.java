import java.util.Scanner;

/*
 * Approach:
 * Store each fighter's attributes in parallel arrays and start with the 
 * first fighter as champion. At the start of each duel, reset both attack 
 * counters. The champion attacks first; a challenger attacks back only 
 * if they survive. Calculate damage using attack, a +5 bonus on every 
 * third attack, and opponent defense, with a minimum of 1. Clamp health at 0. 
 * The survivor becomes champion and carries their remaining health into the 
 * next duel. Print each duel result and the final champion.
 */

public class Solution {
    private static int calculateDamage(int attack, int defense, int attackNumber) {
        // The bonus is based on this fighter's attack count in the current duel.
        int bonus = attackNumber % 3 == 0 ? 5 : 0;
        int damage = attack + bonus - defense;
        if (damage < 1) {
            damage = 1;
        }
        return damage;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int fighterCount = scanner.nextInt();
        String[] names = new String[fighterCount];
        int[] health = new int[fighterCount];
        int[] attack = new int[fighterCount];
        int[] defense = new int[fighterCount];

        for (int i = 0; i < fighterCount; i++) {
            names[i] = scanner.next();
            health[i] = scanner.nextInt();
            attack[i] = scanner.nextInt();
            defense[i] = scanner.nextInt();
        }

        int champion = 0;
        for (int challenger = 1; challenger < fighterCount; challenger++) {
            // Attack counts restart for every duel.
            int championAttackCount = 0;
            int challengerAttackCount = 0;

            while (health[champion] > 0 && health[challenger] > 0) {
                championAttackCount++;
                int damage = calculateDamage(attack[champion], defense[challenger], championAttackCount);
                health[challenger] -= damage;
                if (health[challenger] < 0) {
                    health[challenger] = 0;
                }

                // The challenger retaliates only if the opening strike did not defeat them.
                if (health[challenger] > 0) {
                    challengerAttackCount++;
                    damage = calculateDamage(attack[challenger], defense[champion], challengerAttackCount);
                    health[champion] -= damage;
                    if (health[champion] < 0) {
                        health[champion] = 0;
                    }
                }
            }

            // Keep the winner's remaining health for the next duel.
            if (health[challenger] > 0) {
                champion = challenger;
            }

            System.out.println("Duel " + challenger + ": " + names[champion]
                    + " (" + health[champion] + ")");
        }

        System.out.println("Champion: " + names[champion]);
        System.out.println("Health: " + health[champion]);
        scanner.close();
    }
}
