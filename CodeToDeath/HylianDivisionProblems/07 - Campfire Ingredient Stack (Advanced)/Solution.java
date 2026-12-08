import java.util.Scanner;
import java.util.Stack;

/*
 * Approach:
 * Use a Stack<String> to store ingredients in last-in, first-out order. 
 * PUSH adds an ingredient, POP removes the top only when the stack is not empty, 
 * and PEEK prints the top without removing it or prints EMPTY when the stack 
 * has no items. After all commands, print the remaining count and top ingredient, 
 * using EMPTY for an empty stack.
 */

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int commandCount = scanner.nextInt();
        Stack<String> ingredients = new Stack<>();

        for (int i = 0; i < commandCount; i++) {
            String command = scanner.next();
            if (command.equals("PUSH")) {
                ingredients.push(scanner.next());
            } else if (command.equals("POP")) {
                // An empty POP is intentionally ignored.
                if (!ingredients.isEmpty()) {
                    ingredients.pop();
                }
            } else if (ingredients.isEmpty()) {
                // Handle an empty stack without calling peek().
                System.out.println("Peek: EMPTY");
            } else {
                System.out.println("Peek: " + ingredients.peek());
            }
        }

        System.out.println("Count: " + ingredients.size());
        System.out.println("Top: " + (ingredients.isEmpty() ? "EMPTY" : ingredients.peek()));
        scanner.close();
    }
}
