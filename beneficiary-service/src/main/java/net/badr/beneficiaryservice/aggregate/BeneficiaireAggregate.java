package net.badr.beneficiaryservice.aggregate;

import lombok.NoArgsConstructor;
import net.badr.beneficiaryservice.commands.*;
import net.badr.beneficiaryservice.events.*;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class BeneficiaireAggregate {

    @AggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private TypePersonne typePersonne;

    @CommandHandler
    public BeneficiaireAggregate(CreateBeneficiaireCommand cmd) {
        AggregateLifecycle.apply(new BeneficiaireCreatedEvent(
                cmd.getId(), cmd.getNom(), cmd.getPrenom(), cmd.getRib(), cmd.getTypePersonne()
        ));
    }

    @CommandHandler
    public void handle(UpdateBeneficiaireCommand cmd) {
        AggregateLifecycle.apply(new BeneficiaireUpdatedEvent(
                cmd.getId(), cmd.getNom(), cmd.getPrenom(), cmd.getRib(), cmd.getTypePersonne()
        ));
    }

    @CommandHandler
    public void handle(DeleteBeneficiaireCommand cmd) {
        AggregateLifecycle.apply(new BeneficiaireDeletedEvent(cmd.getId()));
    }

    @EventSourcingHandler
    public void on(BeneficiaireCreatedEvent event) {
        this.id = event.getId();
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.rib = event.getRib();
        this.typePersonne = event.getTypePersonne();
    }

    @EventSourcingHandler
    public void on(BeneficiaireUpdatedEvent event) {
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.rib = event.getRib();
        this.typePersonne = event.getTypePersonne();
    }

    @EventSourcingHandler
    public void on(BeneficiaireDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }
}
