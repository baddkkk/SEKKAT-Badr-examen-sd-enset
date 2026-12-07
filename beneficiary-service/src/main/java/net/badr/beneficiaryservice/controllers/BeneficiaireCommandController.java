package net.badr.beneficiaryservice.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.badr.beneficiaryservice.commands.*;
import net.badr.beneficiaryservice.dtos.*;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/beneficiaires")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BeneficiaireCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> create(@Valid @RequestBody CreateBeneficiaireRequest request) {
        String id = UUID.randomUUID().toString();
        return commandGateway.send(new CreateBeneficiaireCommand(
                id, request.getNom(), request.getPrenom(), request.getRib(), request.getTypePersonne()
        )).thenApply(result -> ResponseEntity.ok(id));
    }

    @PutMapping("/{id}")
    public CompletableFuture<ResponseEntity<String>> update(
            @PathVariable String id,
            @Valid @RequestBody UpdateBeneficiaireRequest request) {
        return commandGateway.send(new UpdateBeneficiaireCommand(
                id, request.getNom(), request.getPrenom(), request.getRib(), request.getTypePersonne()
        )).thenApply(result -> ResponseEntity.ok(id));
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<ResponseEntity<String>> delete(@PathVariable String id) {
        return commandGateway.send(new DeleteBeneficiaireCommand(id))
                .thenApply(result -> ResponseEntity.ok(id));
    }
}
