package net.essadiki.beneficiaryservice.handlers;

import lombok.RequiredArgsConstructor;
import net.essadiki.beneficiaryservice.entities.Beneficiary;
import net.essadiki.beneficiaryservice.events.BeneficiaryCreatedEvent;
import net.essadiki.beneficiaryservice.repositories.BeneficiaryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BeneficiaryEventHandler {

    private final BeneficiaryRepository repository;

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {

        Beneficiary beneficiary = new Beneficiary(
                event.id(),
                event.firstName(),
                event.lastName(),
                event.rib(),
                event.type()
        );

        repository.save(beneficiary);
    }
}