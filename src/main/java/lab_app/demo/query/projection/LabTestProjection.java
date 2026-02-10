package lab_app.demo.query.projection;

import jakarta.transaction.Transactional;
import lab_app.demo.event.LabTestCreatedEvent;
import lab_app.demo.event.LabTestDeletedEvent;
import lab_app.demo.event.LabTestUpdatedEvent;
import lab_app.demo.query.model.LabTestView;
import lab_app.demo.query.repository.LabTestViewRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service

public class LabTestProjection {
    private final LabTestViewRepository repository;

    public LabTestProjection(LabTestViewRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    @Transactional
    public void on(LabTestCreatedEvent evt) {
        LabTestView view = new LabTestView();
        view.setTestId(evt.getTestId());
        view.setPatientName(evt.getPatientName());
        view.setTestType(evt.getTestType());
        view.setStatus(evt.getStatus());
        view.setResult(evt.getResult());
        view.setCreatedAt(evt.getCreatedAt());
        view.setUpdatedAt(evt.getCreatedAt());
        repository.save(view);
    }

    @EventHandler
    @Transactional
    public void on(LabTestUpdatedEvent evt) {
        LabTestView view = repository.findById(evt.getTestId())
                .orElseThrow(() -> new IllegalStateException("Read model not found for testId=" + evt.getTestId()));

        view.setPatientName(evt.getPatientName());
        view.setTestType(evt.getTestType());
        view.setStatus(evt.getStatus());
        view.setResult(evt.getResult());
        view.setUpdatedAt(evt.getUpdatedAt());
        repository.save(view);
    }

    @EventHandler
    @Transactional
    public void on(LabTestDeletedEvent evt) {
        repository.deleteById(evt.getTestId());
    }






}
