package lab_app.demo.query.handler;

import lab_app.demo.query.model.LabTestView;
import lab_app.demo.query.queries.GetAllLabTestsQuery;
import lab_app.demo.query.queries.GetLabTestByIdQuery;
import lab_app.demo.query.repository.LabTestViewRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LabTestQueryHandler {


    private final LabTestViewRepository repository;

    public LabTestQueryHandler(LabTestViewRepository repository) {
        this.repository = repository;
    }

    @QueryHandler
    public List<LabTestView> handle(GetAllLabTestsQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public LabTestView handle(GetLabTestByIdQuery query) {
        return repository.findById(query.getTestId()).orElse(null);
    }


}
