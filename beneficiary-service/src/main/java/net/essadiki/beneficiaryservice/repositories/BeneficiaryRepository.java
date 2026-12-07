package net.essadiki.beneficiaryservice.repositories;

import net.essadiki.beneficiaryservice.entities.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository
        extends JpaRepository<Beneficiary, String> {
}