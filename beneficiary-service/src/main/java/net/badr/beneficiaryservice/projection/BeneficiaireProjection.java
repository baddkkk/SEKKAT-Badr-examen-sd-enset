package net.badr.beneficiaryservice.projection;

import lombok.RequiredArgsConstructor;
import net.badr.beneficiaryservice.entities.Beneficiaire;
import net.badr.beneficiaryservice.events.*;
import net.badr.beneficiaryservice.queries.*;
import net.badr.beneficiaryservice.repositories.BeneficiaireRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BeneficiaireProjection {

    private final BeneficiaireRepository repository;

    @EventHandler
    public void on(BeneficiaireCreatedEvent event) {
        repository.save(Beneficiaire.builder()
                .id(event.getId())
                .nom(event.getNom())
                .prenom(event.getPrenom())
                .rib(event.getRib())
                .typePersonne(event.getTypePersonne())
                .build());
    }

    @EventHandler
    public void on(BeneficiaireUpdatedEvent event) {
        Beneficiaire b = repository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Beneficiaire not found: " + event.getId()));
        b.setNom(event.getNom());
        b.setPrenom(event.getPrenom());
        b.setRib(event.getRib());
        b.setTypePersonne(event.getTypePersonne());
        repository.save(b);
    }

    @EventHandler
    public void on(BeneficiaireDeletedEvent event) {
        repository.deleteById(event.getId());
    }

    @QueryHandler
    public List<Beneficiaire> handle(GetAllBeneficiairesQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Beneficiaire handle(GetBeneficiaireByIdQuery query) {
        return repository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Beneficiaire not found: " + query.getId()));
    }
}
