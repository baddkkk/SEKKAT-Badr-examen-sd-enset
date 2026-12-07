package net.badr.virementservice.aggregate;

import lombok.NoArgsConstructor;
import net.badr.virementservice.commands.*;
import net.badr.virementservice.events.*;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Aggregate
@NoArgsConstructor
public class VirementAggregate {

    @AggregateIdentifier
    private String id;
    private String beneficiaireId;
    private String ribDebit;
    private BigDecimal montant;
    private String description;
    private LocalDateTime date;
    private VirementType type;
    private VirementStatut statut;

    @CommandHandler
    public VirementAggregate(CreateVirementCommand cmd) {
        AggregateLifecycle.apply(new VirementCreatedEvent(
                cmd.getId(), cmd.getBeneficiaireId(), cmd.getRibDebit(),
                cmd.getMontant(), cmd.getDescription(), LocalDateTime.now(), cmd.getType()
        ));
    }

    @CommandHandler
    public void handle(UpdateVirementStatutCommand cmd) {
        AggregateLifecycle.apply(new VirementStatutUpdatedEvent(cmd.getId(), cmd.getStatut()));
    }

    @CommandHandler
    public void handle(CancelVirementCommand cmd) {
        if (this.statut == VirementStatut.EXECUTED) {
            throw new IllegalStateException("Cannot cancel an already executed virement");
        }
        AggregateLifecycle.apply(new VirementCanceledEvent(cmd.getId()));
    }

    @EventSourcingHandler
    public void on(VirementCreatedEvent event) {
        this.id = event.getId();
        this.beneficiaireId = event.getBeneficiaireId();
        this.ribDebit = event.getRibDebit();
        this.montant = event.getMontant();
        this.description = event.getDescription();
        this.date = event.getDate();
        this.type = event.getType();
        this.statut = VirementStatut.PENDING;
    }

    @EventSourcingHandler
    public void on(VirementStatutUpdatedEvent event) {
        this.statut = event.getStatut();
    }

    @EventSourcingHandler
    public void on(VirementCanceledEvent event) {
        this.statut = VirementStatut.CANCELED;
    }
}
