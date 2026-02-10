package lab_app.demo.api;


import lab_app.demo.api.dto.CreateLabTestRequest;
import lab_app.demo.api.dto.UpdateLabTestRequest;
import lab_app.demo.query.model.LabTestView;
import lab_app.demo.service.LabTestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/tests")
public class LabTestController {
    private final LabTestService service;

    public LabTestController(LabTestService service) {
        this.service = service;
    }

    @PostMapping
    public CompletableFuture<String> create(@RequestBody CreateLabTestRequest req) {
        return service.create(req.patientName, req.testType, req.status, req.result);
    }

    @PutMapping("/{testId}")
    public CompletableFuture<Void> update(@PathVariable String testId, @RequestBody UpdateLabTestRequest req) {
        return service.update(testId, req.patientName, req.testType, req.status, req.result);
    }

    @DeleteMapping("/{testId}")
    public CompletableFuture<Void> delete(@PathVariable String testId) {
        return service.delete(testId);
    }

    @GetMapping("/{testId}")
    public CompletableFuture<LabTestView> getById(@PathVariable String testId) {
        return service.getById(testId);
    }

    @GetMapping
    public CompletableFuture<List<LabTestView>> getAll() {
        return service.getAll();
    }


}
