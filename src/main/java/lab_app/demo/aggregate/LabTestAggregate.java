package lab_app.demo.aggregate;


import lab_app.demo.command.CreateLabTestCommand;
import lab_app.demo.command.DeleteLabTestCommand;
import lab_app.demo.command.UpdateLabTestCommand;
import lab_app.demo.event.LabTestCreatedEvent;
import lab_app.demo.event.LabTestDeletedEvent;
import lab_app.demo.event.LabTestUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.Instant;

@Aggregate

public class LabTestAggregate {

    @AggregateIdentifier
    private String testId;

    private boolean deleted;

    public LabTestAggregate() {
        // Required by Axon
    }

    @CommandHandler
    public LabTestAggregate(CreateLabTestCommand cmd) {
        if (cmd.getTestId() == null || cmd.getTestId().isBlank()) {
            throw new IllegalArgumentException("testId is required");
        }

        AggregateLifecycle.apply(new LabTestCreatedEvent(
                cmd.getTestId(),
                cmd.getPatientName(),
                cmd.getTestType(),
                cmd.getStatus(),
                cmd.getResult(),
                Instant.now()
        ));
    }

    @CommandHandler
    public void handle(UpdateLabTestCommand cmd) {
        if (deleted) {
            throw new IllegalStateException("Cannot update a deleted test");
        }

        AggregateLifecycle.apply(new LabTestUpdatedEvent(
                cmd.getTestId(),
                cmd.getPatientName(),
                cmd.getTestType(),
                cmd.getStatus(),
                cmd.getResult(),
                Instant.now()
        ));
    }

    @CommandHandler
    public void handle(DeleteLabTestCommand cmd) {
        if (deleted) {
            return;
        }
        AggregateLifecycle.apply(new LabTestDeletedEvent(cmd.getTestId()));
    }

    @EventSourcingHandler
    public void on(LabTestCreatedEvent evt) {
        this.testId = evt.getTestId();
        this.deleted = false;
    }

    @EventSourcingHandler
    public void on(LabTestDeletedEvent evt) {
        this.deleted = true;
    }


    }
