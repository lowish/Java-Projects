import java.util.Scanner;

public class VLPE {
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("=== Virtual Lab for Physics Experiments ===");
            System.out.println("1. Projectile Motion");
            System.out.println("2. Circuit Experiment");
            System.out.println("3. Optics Experiment");
            System.out.println("0. Exit");

            int choice = readInt("Choose an experiment: ");

            if (choice == 0) {
                running = false;
                continue;
            }

            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice. Please pick 0 to 3.");
                continue;
            }

            try {
                // Polymorphism: one LabActivity reference, three possible objects
                LabActivity experiment = createExperiment(choice);
                experiment.startExperiment();
                System.out.println();
                experiment.displayResults();
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Thank you for using VLPE.");
        input.close();
    }

    private static LabActivity createExperiment(int choice) {
        String experimentName = readLine("Experiment name: ");
        int experimentId = readInt("Experiment ID: ");
        String studentName = readLine("Student name: ");

        switch (choice) {
            case 1: {
                double initialVelocity = readDouble("Initial velocity (m/s): ");
                double launchAngle = readDouble("Launch angle (degrees): ");
                double gravity = readDouble("Gravity (m/s^2): ");
                return new ProjectileMotion(experimentName, experimentId, studentName,
                        initialVelocity, launchAngle, gravity);
            }
            case 2: {
                double voltage = readDouble("Voltage (V): ");
                double current = readDouble("Current (A): ");
                double resistance = readDouble("Resistance (ohm): ");
                return new CircuitExperiment(experimentName, experimentId, studentName,
                        voltage, current, resistance);
            }
            default: {
                double focalLength = readDouble("Focal length: ");
                double objectDistance = readDouble("Object distance: ");
                return new OpticsExperiment(experimentName, experimentId, studentName,
                        focalLength, objectDistance);
            }
        }
    }

    private static String readLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}