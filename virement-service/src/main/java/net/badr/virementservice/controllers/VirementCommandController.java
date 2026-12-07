package net.badr.virementservice.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.badr.virementservice.commands.*;
import net.badr.virementservice.dtos.*;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/virements")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VirementCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> create(@Valid @RequestBody CreateVirementRequest request) {
        String id = UUID.randomUUID().toString();
        return commandGateway.send(new CreateVirementCommand(
                id, request.getBeneficiaireId(), request.getRibDebit(),
                request.getMontant(), request.getDescription(), request.getType()
        )).thenApply(result -> ResponseEntity.ok(id));
    }

    @PatchMapping("/{id}/statut")
    public CompletableFuture<ResponseEntity<String>> updateStatut(
            @PathVariable String id,
            @Valid @RequestBody UpdateVirementStatutRequest request) {
        return commandGateway.send(new UpdateVirementStatutCommand(id, request.getStatut()))
                .thenApply(result -> ResponseEntity.ok(id));
    }

    @PatchMapping("/{id}/cancel")
    public CompletableFuture<ResponseEntity<String>> cancel(@PathVariable String id) {
        return commandGateway.send(new CancelVirementCommand(id))
                .thenApply(result -> ResponseEntity.ok(id));
    }
}
