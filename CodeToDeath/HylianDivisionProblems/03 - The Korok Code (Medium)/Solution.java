import java.util.Scanner;

/*
 * Approach:
 * Read the complete message as a line so spaces are preserved. 
 * Inspect each character once, counting English uppercase or lowercase letters, digits, and other non-space characters as symbols. 
 * Ignore ordinary spaces. Print the three counts with the required labels.
 */

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String message = scanner.nextLine();
        int letters = 0;
        int digits = 0;
        int symbols = 0;

        for (int i = 0; i < message.length(); i++) {
            char ch = message.charAt(i);
            // Classify by the specified ASCII ranges; ordinary spaces are skipped.
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                letters++;
            } else if (ch >= '0' && ch <= '9') {
                digits++;
            } else if (ch != ' ') {
                symbols++;
            }
        }

        System.out.println("Letters: " + letters);
        System.out.println("Digits: " + digits);
        System.out.println("Symbols: " + symbols);
        scanner.close();
    }
}
