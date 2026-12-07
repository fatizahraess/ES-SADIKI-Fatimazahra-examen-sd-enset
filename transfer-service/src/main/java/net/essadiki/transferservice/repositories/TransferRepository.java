package net.essadiki.transferservice.repositories;

import net.essadiki.transferservice.entities.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository
        extends JpaRepository<Transfer, String> {
}