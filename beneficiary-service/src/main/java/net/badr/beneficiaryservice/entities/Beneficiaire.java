package net.badr.beneficiaryservice.entities;

import jakarta.persistence.*;
import lombok.*;
import net.badr.beneficiaryservice.commands.TypePersonne;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiaire {
    @Id
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    @Enumerated(EnumType.STRING)
    private TypePersonne typePersonne;
}
