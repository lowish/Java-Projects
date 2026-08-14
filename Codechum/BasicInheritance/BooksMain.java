package BasicInheritance;

import java.util.Scanner;

public class BooksMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String title = sc.nextLine();
        String author = sc.nextLine();
        String publisher = sc.nextLine();

        PrintedBook pb = new PrintedBook(title, author, publisher);
        pb.printDetails();
    }
}
