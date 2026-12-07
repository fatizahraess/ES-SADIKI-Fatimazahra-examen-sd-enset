package net.essadiki.transferservice.handlers;

import lombok.RequiredArgsConstructor;
import net.essadiki.transferservice.entities.Transfer;
import net.essadiki.transferservice.events.*;
import net.essadiki.transferservice.repositories.TransferRepository;

import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransferEventHandler {

    private final TransferRepository repository;

    @EventHandler
    public void on(TransferCreatedEvent event) {

        Transfer transfer = new Transfer(
                event.id(),
                event.beneficiaryId(),
                event.sourceRib(),
                event.amount(),
                event.description(),
                event.date(),
                event.type(),
                event.status()
        );

        repository.save(transfer);
    }

    @EventHandler
    public void on(TransferStatusUpdatedEvent event) {

        Transfer transfer = repository.findById(event.id())
                .orElseThrow(() ->
                        new IllegalArgumentException("Transfer not found"));

        transfer.setStatus(event.status());

        repository.save(transfer);
    }
}