package net.badr.virementservice.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.badr.virementservice.commands.VirementStatut;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VirementStatutUpdatedEvent {
    private String id;
    private VirementStatut statut;
}
