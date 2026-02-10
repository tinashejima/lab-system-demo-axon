package lab_app.demo.event;

public class LabTestCompletedEvent {
    private final String testId;
    private final String result;

    public LabTestCompletedEvent(String testId, String result) {
        this.testId = testId;
        this.result = result;

    }
    public String getTestId() { return testId; }
    public String getResult() { return result; }

}
