package lab_app.demo.query.queries;

public class GetLabTestByIdQuery {
    private final String testId;

    public GetLabTestByIdQuery(String testId) {
        this.testId = testId;
    }

    public String getTestId() { return testId; }
}
