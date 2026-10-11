import java.util.Scanner;

public class OpticsExperiment extends LabActivity {
    private double focalLength;
    private double objectDistance;
    private double imageDistance;
    private double magnification;

    public OpticsExperiment(
            String experimentName,
            int experimentId,
            String studentName,
            double focalLength,
            double objectDistance) {
        super(experimentName, experimentId, studentName);
        if (objectDistance == focalLength) {
            throw new IllegalArgumentException("Object distance must not equal focal length.");
        }
        this.focalLength = focalLength;
        this.objectDistance = objectDistance;
    }

    @Override
    public void calculate() {
        calculateImageDistance();
        calculateMagnification();
        result = magnification;
    }

    public void calculateImageDistance() {
        imageDistance = (focalLength * objectDistance) / (objectDistance - focalLength);
    }

    public void calculateMagnification() {
        if (objectDistance == 0) {
            throw new IllegalStateException("Object distance must not be zero.");
        }
        magnification = -imageDistance / objectDistance;
    }

    @Override
    public void displayResults() {
        System.out.printf(
                "Experiment: %s%nStudent: %s%nImage distance: %.2f%n"
                        + "Magnification: %.2f%n",
                experimentName, studentName, imageDistance, magnification);
    }

    public double getFocalLength() {
        return focalLength;
    }

    public double getObjectDistance() {
        return objectDistance;
    }

    public double getImageDistance() {
        return imageDistance;
    }

    public double getMagnification() {
        return magnification;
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

        System.out.print("Focal length: ");
        double focalLength = input.nextDouble();

        System.out.print("Object distance: ");
        double objectDistance = input.nextDouble();

        OpticsExperiment experiment = new OpticsExperiment(
                experimentName,
                experimentId,
                studentName,
                focalLength,
                objectDistance);

        experiment.startExperiment();
        experiment.displayResults();
    }
}
