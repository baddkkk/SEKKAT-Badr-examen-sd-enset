package net.badr.beneficiaryservice.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import net.badr.beneficiaryservice.commands.TypePersonne;

@Data
public class CreateBeneficiaireRequest {
    @NotBlank
    private String nom;
    @NotBlank
    private String prenom;
    @NotBlank
    private String rib;
    @NotNull
    private TypePersonne typePersonne;
}
