package Exceptions;

import java.util.Scanner;

public class CutOffPeriod {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int sizeAr = input.nextInt();

        double[] arr = new double[sizeAr];
        for (int i = 0; i < sizeAr; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextDouble();
        }
        
        System.out.print("Enter the index of the element to print: ");
        int x = input.nextInt();
        try {
            double element = arr[x];
            System.out.printf("Element at index %d: %.2f\n", x, element);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index " + x + " is invalid.");
        }
    }
}