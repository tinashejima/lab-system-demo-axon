package lab_app.demo.command;


import org.axonframework.modelling.command.TargetAggregateIdentifier;



public class CreateLabTestCommand {
    @TargetAggregateIdentifier
    private final String testId;
    private final String patientName;
    private final String testType;
    private final String status;
    private final String result;

    public CreateLabTestCommand(String testId, String patientName, String testType, String status, String result) {
        this.testId = testId;
        this.patientName = patientName;
        this.testType = testType;
        this.status = status;
        this.result = result;
    }

    public String getTestId() { return testId; }
    public String getPatientName() { return patientName; }
    public String getTestType() { return testType; }
    public String getStatus() { return status; }
    public String getResult() { return result; }

}


