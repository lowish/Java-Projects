package Set;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ExclusiveClubMembers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Club A Input ---
        System.out.print("How many members in Club A: ");
        int countA = Integer.parseInt(scanner.nextLine().trim());
        Set<String> clubA = new HashSet<>();
        for (int i = 1; i <= countA; i++) {
            System.out.print("Enter Club A member " + i + ": ");
            clubA.add(scanner.nextLine());
        }

        // --- Club B Input ---
        System.out.print("How many members in Club B: ");
        int countB = Integer.parseInt(scanner.nextLine().trim());
        Set<String> clubB = new HashSet<>();
        for (int i = 1; i <= countB; i++) {
            System.out.print("Enter Club B member " + i + ": ");
            clubB.add(scanner.nextLine());
        }

        System.out.println(); // Blank line before output

        // --- Calculate Symmetric Difference ---
        // Union (A ∪ B)
        Set<String> union = new HashSet<>(clubA);
        union.addAll(clubB);

        // Intersection (A ∩ B)
        Set<String> intersection = new HashSet<>(clubA);
        intersection.retainAll(clubB);

        // Symmetric Difference = Union - Intersection
        Set<String> exclusiveMembers = new HashSet<>(union);
        exclusiveMembers.removeAll(intersection);

        // --- Output Results ---
        System.out.println("Club A members: " + clubA);
        System.out.println("Club B members: " + clubB);
        System.out.println("Exclusive members (in A or B, but not both): " + exclusiveMembers);

        scanner.close();
    }
}