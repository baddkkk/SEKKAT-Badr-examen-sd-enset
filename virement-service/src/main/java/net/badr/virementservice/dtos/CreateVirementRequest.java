package net.badr.virementservice.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import net.badr.virementservice.commands.VirementType;
import java.math.BigDecimal;

@Data
public class CreateVirementRequest {
    @NotBlank
    private String beneficiaireId;
    @NotBlank
    private String ribDebit;
    @NotNull
    @DecimalMin("0.01")
    private BigDecimal montant;
    private String description;
    @NotNull
    private VirementType type;
}
