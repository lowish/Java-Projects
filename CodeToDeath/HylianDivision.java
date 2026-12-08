package CodeToDeath;

public class HylianDivision {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int grade = scanner.nextInt();

        if(grade < 0  || grade > 100) {
            System.out.println("Invalid Grade");
        } else (grade >= 90) {
            System.out.println("Pass Grade");
        }

        


    }
}
