package net.badr.beneficiaryservice.controllers;

import lombok.RequiredArgsConstructor;
import net.badr.beneficiaryservice.entities.Beneficiaire;
import net.badr.beneficiaryservice.queries.*;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/beneficiaires")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BeneficiaireQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Beneficiaire>> getAll() {
        return queryGateway.query(new GetAllBeneficiairesQuery(), ResponseTypes.multipleInstancesOf(Beneficiaire.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<Beneficiaire> getById(@PathVariable String id) {
        return queryGateway.query(new GetBeneficiaireByIdQuery(id), ResponseTypes.instanceOf(Beneficiaire.class));
    }
}
