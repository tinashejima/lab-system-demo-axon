package lab_app.demo.event;

public class LabTestDeletedEvent {

    private final String testId;

    public LabTestDeletedEvent(String testId) {
        this.testId = testId;
    }

    public String getTestId() { return testId; }
}
