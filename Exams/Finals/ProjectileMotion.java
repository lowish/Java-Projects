import java.util.Scanner;

public class ProjectileMotion extends LabActivity {
    private double initialVelocity;
    private double launchAngle;
    private double gravity;
    private double timeOfFlight;
    private double maximumHeight;
    private double horizontalRange;

    public ProjectileMotion(
            String experimentName,
            int experimentId,
            String studentName,
            double initialVelocity,
            double launchAngle,
            double gravity) {
        super(experimentName, experimentId, studentName);
        if (gravity <= 0) {
            throw new IllegalArgumentException("Gravity must be greater than zero.");
        }
        this.initialVelocity = initialVelocity;
        this.launchAngle = launchAngle;
        this.gravity = gravity;
    }

    @Override
    public void calculate() {
        calculateTimeOfFlight();
        calculateMaximumHeight();
        calculateRange();
        result = horizontalRange;
    }

    public void calculateTimeOfFlight() {
        double angle = Math.toRadians(launchAngle);
        timeOfFlight = (2 * initialVelocity * Math.sin(angle)) / gravity;
    }

    public void calculateMaximumHeight() {
        double verticalVelocity = initialVelocity * Math.sin(Math.toRadians(launchAngle));
        maximumHeight = (verticalVelocity * verticalVelocity) / (2 * gravity);
    }

    public void calculateRange() {
        horizontalRange = (initialVelocity * initialVelocity
                * Math.sin(Math.toRadians(2 * launchAngle))) / gravity;
    }

    @Override
    public void displayResults() {
        System.out.printf(
                "Experiment: %s%nStudent: %s%nTime of flight: %.2f s%n"
                        + "Maximum height: %.2f m%nHorizontal range: %.2f m%n",
                experimentName, studentName, timeOfFlight, maximumHeight, horizontalRange);
    }

    public double getInitialVelocity() {
        return initialVelocity;
    }

    public double getLaunchAngle() {
        return launchAngle;
    }

    public double getGravity() {
        return gravity;
    }

    public double getTimeOfFlight() {
        return timeOfFlight;
    }

    public double getMaximumHeight() {
        return maximumHeight;
    }

    public double getHorizontalRange() {
        return horizontalRange;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Experiment name: ");
        String experimentName = input.nextLine();

        System.out.print("Experiment ID: ");
        int experimentId = input.nextInt();

        input.nextLine();

        System.out.print("Student name: ");
        String studentName = input.nextLine();

        System.out.print("Initial velocity: ");
        double initialVelocity = input.nextDouble();

        System.out.print("Launch angle: ");
        double launchAngle = input.nextDouble();

        System.out.print("Gravity: ");
        double gravity = input.nextDouble();

        ProjectileMotion experiment = new ProjectileMotion(
                experimentName,
                experimentId,
                studentName,
                initialVelocity,
                launchAngle,
                gravity);

        experiment.startExperiment();
        experiment.displayResults();
    }
}
