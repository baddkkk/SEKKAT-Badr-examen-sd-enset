package net.badr.beneficiaryservice.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@AllArgsConstructor
public class DeleteBeneficiaireCommand {
    @TargetAggregateIdentifier
    private String id;
}
