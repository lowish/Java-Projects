import java.util.Scanner;

/*
 * Approach:
 * Track energy, durability, successful commands, failed charges, and failed 
 * uses while processing commands in order. Accept CHARGE only if energy will 
 * remain at most 100. Accept USE only if durability is positive and energy 
 * covers its cost; then subtract energy and reduce durability no lower than 
 * 0. Failed charges and uses do not change the device. REPAIR always succeeds 
 * and increases durability no higher than 100. Print the final state and counters.
 */

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int energy = scanner.nextInt();
        int durability = scanner.nextInt();
        int commandCount = scanner.nextInt();
        int successful = 0;
        int failedCharges = 0;
        int failedUses = 0;

        for (int i = 0; i < commandCount; i++) {
            String command = scanner.next();

            if (command.equals("CHARGE")) {
                int amount = scanner.nextInt();
                // Reject over-capacity charges before changing energy.
                if (energy + amount <= 100) {
                    energy += amount;
                    successful++;
                } else {
                    failedCharges++;
                }
            } else if (command.equals("USE")) {
                int energyCost = scanner.nextInt();
                int damage = scanner.nextInt();
                // Check both USE preconditions before mutating device state.
                if (durability > 0 && energy >= energyCost) {
                    energy -= energyCost;
                    durability -= damage;
                    if (durability < 0) {
                        durability = 0;
                    }
                    successful++;
                } else {
                    failedUses++;
                }
            } else {
                int amount = scanner.nextInt();
                durability += amount;
                if (durability > 100) {
                    durability = 100;
                }
                successful++;
            }
        }

        System.out.println("Energy: " + energy);
        System.out.println("Durability: " + durability);
        System.out.println("Successful: " + successful);
        System.out.println("Failed charges: " + failedCharges);
        System.out.println("Failed uses: " + failedUses);
        scanner.close();
    }
}
