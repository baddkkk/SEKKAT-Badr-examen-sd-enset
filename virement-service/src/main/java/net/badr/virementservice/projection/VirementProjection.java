package net.badr.virementservice.projection;

import lombok.RequiredArgsConstructor;
import net.badr.virementservice.commands.VirementStatut;
import net.badr.virementservice.entities.Virement;
import net.badr.virementservice.events.*;
import net.badr.virementservice.queries.*;
import net.badr.virementservice.repositories.VirementRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class VirementProjection {

    private final VirementRepository repository;

    @EventHandler
    public void on(VirementCreatedEvent event) {
        repository.save(Virement.builder()
                .id(event.getId())
                .beneficiaireId(event.getBeneficiaireId())
                .ribDebit(event.getRibDebit())
                .montant(event.getMontant())
                .description(event.getDescription())
                .date(event.getDate())
                .type(event.getType())
                .statut(VirementStatut.PENDING)
                .build());
    }

    @EventHandler
    public void on(VirementStatutUpdatedEvent event) {
        Virement v = repository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Virement not found: " + event.getId()));
        v.setStatut(event.getStatut());
        repository.save(v);
    }

    @EventHandler
    public void on(VirementCanceledEvent event) {
        Virement v = repository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Virement not found: " + event.getId()));
        v.setStatut(VirementStatut.CANCELED);
        repository.save(v);
    }

    @QueryHandler
    public List<Virement> handle(GetAllVirementsQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Virement handle(GetVirementByIdQuery query) {
        return repository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Virement not found: " + query.getId()));
    }

    @QueryHandler
    public List<Virement> handle(GetVirementsByBeneficiaireQuery query) {
        return repository.findByBeneficiaireId(query.getBeneficiaireId());
    }
}
