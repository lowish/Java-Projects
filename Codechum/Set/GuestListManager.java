package Set;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class GuestListManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<String> guestList = new HashSet<>();
        
        System.out.print("Enter the number of initial guests: ");
        int numGuests = Integer.parseInt(sc.nextLine().trim());
        
        for (int i = 1; i <= numGuests; i++) {
            System.out.print("Enter name for initial guest " + i + ": ");
            String name = sc.nextLine();
            guestList.add(name);
        }
        
        System.out.println("Initial guest list: " + guestList + "\n");
        
        System.out.print("Enter a guest name to remove: ");
        String removeGuest = sc.nextLine();
        
        if (guestList.remove(removeGuest)) {
            System.out.println("Removed '" + removeGuest + "' from the list.");
        } else {
            System.out.println("'" + removeGuest + "' was not found on the list.");
        }
        
        System.out.println("Guest list after removal attempt: " + guestList + "\n");
        
        System.out.print("Enter a guest name to check if invited: ");
        String checkGuest = sc.nextLine();
        
        if (guestList.contains(checkGuest)) {
            System.out.println("Yes, '" + checkGuest + "' is invited.\n");
        } else {
            System.out.println("No, '" + checkGuest + "' is not invited.\n");
        }
        
        System.out.println("--- Final Guest List Status ---");
        System.out.println("Total guests: " + guestList.size());
        System.out.println("Guest names: " + guestList);
        System.out.println("Is the guest list empty? " + guestList.isEmpty());
        
        sc.close();
    }
}