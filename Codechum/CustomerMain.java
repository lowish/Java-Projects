package Codechum;

import java.util.Scanner;

public class CustomerMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Customer[] customers = new Customer[3];

        System.out.println("INPUTTING VALUES");
        System.out.println();

        for (int i = 0; i < customers.length; i++) {
            customers[i] = new Customer();
            System.out.println("Customer #" + (i + 1));
            
            System.out.print("Enter Customer No: ");
            customers[i].customerNo = sc.nextInt();
            sc.nextLine(); 

            System.out.print("Enter Customer Name: ");
            customers[i].customerName = sc.nextLine();

            System.out.print("Enter Item Description: ");
            customers[i].itemDescription = sc.nextLine();

            System.out.print("Enter Item Price: ");
            customers[i].itemPrice = sc.nextDouble();
            sc.nextLine(); 

            System.out.print("Enter Quantity: ");
            customers[i].quantity = sc.nextInt();
            sc.nextLine(); 

            System.out.println();
            System.out.println("Shipping Mode Menu");
            System.out.println("[NDD]   - Next Day Delivery");
            System.out.println("[DHLEX] - DHL Delivery Express");
            System.out.println("[FEDEX] - FEDEX Ground");
            System.out.print("Enter Shipping Mode: ");
            customers[i].shippingMode = sc.nextLine();

            customers[i].computeBill();
            System.out.println();
        }
        
        System.out.println("DISPLAYING VALUES OF ARRAY OF OBJECTS");
        System.out.println();

        for (int i = 0; i < customers.length; i++) {
            System.out.println("Customer #" + (i + 1));
            System.out.println();
            customers[i].display();
            
            if (i < customers.length - 1) {
                System.out.println();
            }
        }
        sc.close();
    }
}
