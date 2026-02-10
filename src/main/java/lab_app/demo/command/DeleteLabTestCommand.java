package lab_app.demo.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class DeleteLabTestCommand {

    @TargetAggregateIdentifier
    private final String testId;

    public DeleteLabTestCommand(String testId) {
        this.testId = testId;
    }

    public String getTestId() { return testId; }
}
