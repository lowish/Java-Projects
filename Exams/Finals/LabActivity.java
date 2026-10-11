public abstract class LabActivity {
    protected String experimentName;
    protected int experimentId;
    protected String studentName;
    protected double result;

    protected LabActivity(String experimentName, int experimentId, String studentName) {
        this.experimentName = experimentName;
        this.experimentId = experimentId;
        this.studentName = studentName;
    }

    public void startExperiment() {
        result = 0.0;
        calculate();
    }

    public abstract void calculate();

    public abstract void displayResults();

    public double getResult() {
        return result;
    }

    public String getExperimentName() {
        return experimentName;
    }

    public int getExperimentId() {
        return experimentId;
    }

    public String getStudentName() {
        return studentName;
    }
}
