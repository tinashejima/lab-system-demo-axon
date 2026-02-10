package lab_app.demo.command;


import org.axonframework.modelling.command.TargetAggregateIdentifier;


public class CompleteLabTestCommand {
    @TargetAggregateIdentifier
    private final String testId;
    private final String result;

    public CompleteLabTestCommand(String testId, String patientName, String testType, String status, String result) {
        this.testId = testId;

        this.result = result;
    }

    public String getTestId() { return testId; }
    public String getResult() { return result; }

}
