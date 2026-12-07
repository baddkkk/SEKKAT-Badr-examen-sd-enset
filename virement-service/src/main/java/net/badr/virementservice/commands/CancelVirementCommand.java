package net.badr.virementservice.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@AllArgsConstructor
public class CancelVirementCommand {
    @TargetAggregateIdentifier
    private String id;
}
