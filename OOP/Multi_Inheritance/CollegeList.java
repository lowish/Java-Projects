import java.util.Scanner;

public class CollegeList {
    private static final int MAX_COLLEGE_EMPLOYEES = 4;
    private static final int MAX_FACULTY = 3;
    private static final int MAX_STUDENTS = 7;

    private final CollegeEmployee[] collegeEmployees = new CollegeEmployee[MAX_COLLEGE_EMPLOYEES];
    private final Faculty[] faculty = new Faculty[MAX_FACULTY];
    private final Student[] students = new Student[MAX_STUDENTS];

    public static void main(String[] args) {
        CollegeList collegeList = new CollegeList();
        Scanner input = new Scanner(System.in);
        char choice;

        do {
            displayMenu();
            System.out.print("Enter Choice : ");
            String entry = input.nextLine().trim();
            choice = entry.isEmpty() ? ' ' : Character.toUpperCase(entry.charAt(0));

            switch (choice) {
                case 'C':
                    collegeList.addCollegeEmployee(input);
                    break;
                case 'F':
                    collegeList.addFaculty(input);
                    break;
                case 'S':
                    collegeList.addStudent(input);
                    break;
                case 'Q':
                    break;
                default:
                    System.out.println("Invalid choice. Please enter C, F, S, or Q.");
            }
        } while (choice != 'Q');

        collegeList.displayReport();
    }

    private static void displayMenu() {
        System.out.println("[C]    CollegeEmployee");
        System.out.println("[F]    Faculty");
        System.out.println("[S]    Student");
        System.out.println("[Q]    Quit");
    }

    public boolean addCollegeEmployee(CollegeEmployee employee) {
        for (int index = 0; index < collegeEmployees.length; index++) {
            if (collegeEmployees[index] == null) {
                collegeEmployees[index] = employee;
                return true;
            }
        }
        return false;
    }

    public void addCollegeEmployee(Scanner input) {
        CollegeEmployee employee = new CollegeEmployee();
        employee.setPerson(input);
        if (!addCollegeEmployee(employee)) {
            System.out.println("The CollegeEmployee list is full.");
        }
    }

    public boolean addFaculty(Faculty employee) {
        for (int index = 0; index < faculty.length; index++) {
            if (faculty[index] == null) {
                faculty[index] = employee;
                return true;
            }
        }
        return false;
    }

    public void addFaculty(Scanner input) {
        Faculty employee = new Faculty();
        employee.setPerson(input);
        if (!addFaculty(employee)) {
            System.out.println("The Faculty list is full.");
        }
    }

    public boolean addStudent(Student student) {
        for (int index = 0; index < students.length; index++) {
            if (students[index] == null) {
                students[index] = student;
                return true;
            }
        }
        return false;
    }

    public void addStudent(Scanner input) {
        Student student = new Student();
        student.setPerson(input);
        if (!addStudent(student)) {
            System.out.println("The Student list is full.");
        }
    }

    public void displayReport() {
        System.out.println();
        System.out.println("Displaying CollegeEmployee Details");
        displayPeople(collegeEmployees);
        System.out.println();
        System.out.println("Displaying Faculty Details");
        displayPeople(faculty);
        System.out.println();
        System.out.println("Displaying Student Details");
        displayPeople(students);
    }

    private void displayPeople(Person[] people) {
        for (Person person : people) {
            if (person != null) {
                person.display();
                System.out.println();
            }
        }
    }
}
