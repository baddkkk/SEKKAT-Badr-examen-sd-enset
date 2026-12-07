package net.badr.virementservice.entities;

import jakarta.persistence.*;
import lombok.*;
import net.badr.virementservice.commands.VirementStatut;
import net.badr.virementservice.commands.VirementType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Virement {
    @Id
    private String id;
    private String beneficiaireId;
    private String ribDebit;
    private BigDecimal montant;
    private String description;
    private LocalDateTime date;
    @Enumerated(EnumType.STRING)
    private VirementType type;
    @Enumerated(EnumType.STRING)
    private VirementStatut statut;
}
