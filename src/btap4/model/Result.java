package btap4.model;

public class Result {
    private int patientId;
    private String testName;
    private double value;

    public Result(int patientId, String testName, double value) {
        this.patientId = patientId;
        this.testName = testName;
        this.value = value;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getTestName() {
        return testName;
    }

    public double getValue() {
        return value;
    }
}
