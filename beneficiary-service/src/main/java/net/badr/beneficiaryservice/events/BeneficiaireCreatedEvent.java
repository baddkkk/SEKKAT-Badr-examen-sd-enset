package net.badr.beneficiaryservice.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.badr.beneficiaryservice.commands.TypePersonne;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BeneficiaireCreatedEvent {
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private TypePersonne typePersonne;
}
