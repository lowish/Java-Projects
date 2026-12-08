import java.util.Scanner;

/*
 * Approach:
 * Calculate each horse's rating as 2 * speed + stamina + temperament and store the name 
 * and rating at matching indices in parallel arrays. Use bubble sort to arrange ratings 
 * from highest to lowest, swapping names whenever their ratings move. Swap only when the 
 * left rating is strictly lower, so equal-rated horses remain in their original order. 
 * Print the sorted horses with ranks starting at 1.
 */

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int horseCount = scanner.nextInt();
        String[] names = new String[horseCount];
        int[] ratings = new int[horseCount];

        for (int i = 0; i < horseCount; i++) {
            names[i] = scanner.next();
            int speed = scanner.nextInt();
            int stamina = scanner.nextInt();
            int temperament = scanner.nextInt();
            ratings[i] = 2 * speed + stamina + temperament;
        }

        // Keep each name paired with its rating; strict comparison preserves ties.
        for (int end = horseCount - 1; end > 0; end--) {
            for (int i = 0; i < end; i++) {
                if (ratings[i] < ratings[i + 1]) {
                    int tempRating = ratings[i];
                    ratings[i] = ratings[i + 1];
                    ratings[i + 1] = tempRating;

                    String tempName = names[i];
                    names[i] = names[i + 1];
                    names[i + 1] = tempName;
                }
            }
        }

        for (int i = 0; i < horseCount; i++) {
            System.out.println((i + 1) + ". " + names[i] + " - " + ratings[i]);
        }
        scanner.close();
    }
}
