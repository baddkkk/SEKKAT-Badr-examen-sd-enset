package net.badr.virementservice.controllers;

import lombok.RequiredArgsConstructor;
import net.badr.virementservice.entities.Virement;
import net.badr.virementservice.queries.*;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/virements")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VirementQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Virement>> getAll() {
        return queryGateway.query(new GetAllVirementsQuery(), ResponseTypes.multipleInstancesOf(Virement.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<Virement> getById(@PathVariable String id) {
        return queryGateway.query(new GetVirementByIdQuery(id), ResponseTypes.instanceOf(Virement.class));
    }

    @GetMapping("/beneficiaire/{beneficiaireId}")
    public CompletableFuture<List<Virement>> getByBeneficiaire(@PathVariable String beneficiaireId) {
        return queryGateway.query(new GetVirementsByBeneficiaireQuery(beneficiaireId), ResponseTypes.multipleInstancesOf(Virement.class));
    }
}
