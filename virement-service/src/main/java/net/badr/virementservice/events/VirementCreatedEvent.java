package net.badr.virementservice.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.badr.virementservice.commands.VirementType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VirementCreatedEvent {
    private String id;
    private String beneficiaireId;
    private String ribDebit;
    private BigDecimal montant;
    private String description;
    private LocalDateTime date;
    private VirementType type;
}
