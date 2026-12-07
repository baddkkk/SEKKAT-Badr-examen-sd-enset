package net.badr.virementservice.repositories;

import net.badr.virementservice.entities.Virement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VirementRepository extends JpaRepository<Virement, String> {
    List<Virement> findByBeneficiaireId(String beneficiaireId);
}
