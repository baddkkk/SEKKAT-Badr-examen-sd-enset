package net.badr.virementservice.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@AllArgsConstructor
public class UpdateVirementStatutCommand {
    @TargetAggregateIdentifier
    private String id;
    private VirementStatut statut;
}
