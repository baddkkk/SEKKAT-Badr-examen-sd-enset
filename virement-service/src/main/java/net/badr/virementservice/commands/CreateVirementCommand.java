package net.badr.virementservice.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class CreateVirementCommand {
    @TargetAggregateIdentifier
    private String id;
    private String beneficiaireId;
    private String ribDebit;
    private BigDecimal montant;
    private String description;
    private VirementType type;
}
