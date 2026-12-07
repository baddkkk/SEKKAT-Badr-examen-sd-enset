package net.badr.virementservice.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import net.badr.virementservice.commands.VirementStatut;

@Data
public class UpdateVirementStatutRequest {
    @NotNull
    private VirementStatut statut;
}
