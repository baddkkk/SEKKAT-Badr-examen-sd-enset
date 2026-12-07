package net.badr.beneficiaryservice.repositories;

import net.badr.beneficiaryservice.entities.Beneficiaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaireRepository extends JpaRepository<Beneficiaire, String> {
}
