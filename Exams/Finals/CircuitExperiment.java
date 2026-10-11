import java.util.Scanner;

public class CircuitExperiment extends LabActivity {
    private double voltage;
    private double current;
    private double resistance;
    private double power;

    public CircuitExperiment(
            String experimentName,
            int experimentId,
            String studentName,
            double voltage,
            double current,
            double resistance) {
        super(experimentName, experimentId, studentName);
        this.voltage = voltage;
        this.current = current;
        this.resistance = resistance;
    }

    @Override
    public void calculate() {
        if (resistance > 0) {
            calculateCurrent();
        } else if (current != 0) {
            calculateResistance();
        }
        calculatePower();
        result = power;
    }

    public void calculateCurrent() {
        if (resistance == 0) {
            throw new IllegalStateException("Resistance must not be zero.");
        }
        current = voltage / resistance;
    }

    public void calculateResistance() {
        if (current == 0) {
            throw new IllegalStateException("Current must not be zero.");
        }
        resistance = voltage / current;
    }

    public void calculatePower() {
        power = voltage * current;
    }

    @Override
    public void displayResults() {
        System.out.printf(
                "Experiment: %s%nStudent: %s%nCurrent: %.2f A%n"
                        + "Resistance: %.2f ohm%nPower: %.2f W%n",
                experimentName, studentName, current, resistance, power);
    }

    public double getVoltage() {
        return voltage;
    }

    public double getCurrent() {
        return current;
    }

    public double getResistance() {
        return resistance;
    }

    public double getPower() {
        return power;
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

        System.out.print("Voltage: ");
        double voltage = input.nextDouble();

        System.out.print("Current: ");
        double current = input.nextDouble();

        System.out.print("Resistance: ");
        double resistance = input.nextDouble();

        CircuitExperiment experiment = new CircuitExperiment(
                experimentName,
                experimentId,
                studentName,
                voltage,
                current,
                resistance);

        experiment.startExperiment();
        experiment.displayResults();
    }
}
