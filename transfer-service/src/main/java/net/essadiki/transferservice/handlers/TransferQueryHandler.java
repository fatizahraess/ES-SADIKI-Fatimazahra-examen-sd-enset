package net.essadiki.transferservice.handlers;

import lombok.RequiredArgsConstructor;
import net.essadiki.transferservice.entities.Transfer;
import net.essadiki.transferservice.queries.*;
import net.essadiki.transferservice.repositories.TransferRepository;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransferQueryHandler {

    private final TransferRepository repository;

    @QueryHandler
    public Transfer[] handle(GetAllTransfersQuery query) {
        return repository.findAll().toArray(Transfer[]::new);
    }

    @QueryHandler
    public Transfer handle(GetTransferByIdQuery query) {
        return repository.findById(query.id())
                .orElseThrow(() ->
                        new IllegalArgumentException("Transfer not found"));
    }
}