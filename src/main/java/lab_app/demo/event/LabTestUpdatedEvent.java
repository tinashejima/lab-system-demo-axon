package lab_app.demo.event;

import java.time.Instant;

public class LabTestUpdatedEvent {
    private final String testId;
    private final String patientName;
    private final String testType;
    private final String status;
    private final String result;
    private final Instant updatedAt;

    public LabTestUpdatedEvent(String testId, String patientName, String testType, String status, String result, Instant updatedAt) {
        this.testId = testId;
        this.patientName = patientName;
        this.testType = testType;
        this.status = status;
        this.result = result;
        this.updatedAt = updatedAt;
    }

    public String getTestId() { return testId; }
    public String getPatientName() { return patientName; }
    public String getTestType() { return testType; }
    public String getStatus() { return status; }
    public String getResult() { return result; }
    public Instant getUpdatedAt() { return updatedAt; }
}
