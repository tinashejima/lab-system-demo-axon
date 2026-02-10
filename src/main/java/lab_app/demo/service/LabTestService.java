package lab_app.demo.service;

import lab_app.demo.command.CreateLabTestCommand;
import lab_app.demo.command.DeleteLabTestCommand;
import lab_app.demo.command.UpdateLabTestCommand;
import lab_app.demo.query.model.LabTestView;
import lab_app.demo.query.queries.GetAllLabTestsQuery;
import lab_app.demo.query.queries.GetLabTestByIdQuery;
import lab_app.demo.query.repository.LabTestViewRepository;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class LabTestService {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    private final LabTestViewRepository labTestViewRepository;

    public LabTestService(CommandGateway commandGateway,
                          QueryGateway queryGateway,
                          LabTestViewRepository labTestViewRepository) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
        this.labTestViewRepository = labTestViewRepository;
    }



    public CompletableFuture<String> create(String patientName, String testType, String status, String result) {
        if (labTestViewRepository.existsByPatientNameAndTestType(patientName, testType)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A test already exists for patientName=" + patientName + " and testType=" + testType
            );
        }

        String id = UUID.randomUUID().toString();
        return commandGateway.send(new CreateLabTestCommand(id, patientName, testType, status, result));
    }

    public CompletableFuture<Void> update(String testId, String patientName, String testType, String status, String result) {
        return commandGateway.send(new UpdateLabTestCommand(testId, patientName, testType, status, result));
    }

    public CompletableFuture<Void> delete(String testId) {
        return commandGateway.send(new DeleteLabTestCommand(testId));
    }

    public CompletableFuture<LabTestView> getById(String testId) {
        return queryGateway.query(new GetLabTestByIdQuery(testId), ResponseTypes.instanceOf(LabTestView.class));
    }

    public CompletableFuture<List<LabTestView>> getAll() {
        return queryGateway.query(new GetAllLabTestsQuery(), ResponseTypes.multipleInstancesOf(LabTestView.class));
    }
}
