package net.essadiki.transferservice.controllers;

import lombok.RequiredArgsConstructor;
import net.essadiki.transferservice.commands.*;
import net.essadiki.transferservice.dtos.*;
import net.essadiki.transferservice.entities.Transfer;
import net.essadiki.transferservice.queries.*;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferController {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    @PostMapping
    public ResponseEntity<?> create(
            @RequestBody CreateTransferRequest request) {

        String id = UUID.randomUUID().toString();

        try {
            commandGateway.sendAndWait(
                    new CreateTransferCommand(
                            id,
                            request.beneficiaryId(),
                            request.sourceRib(),
                            request.amount(),
                            request.description(),
                            LocalDateTime.now(),
                            request.type()
                    )
            );

            return ResponseEntity.status(201).body(id);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable String id,
            @RequestBody UpdateTransferStatusRequest request) {

        try {
            commandGateway.sendAndWait(
                    new UpdateTransferStatusCommand(
                            id,
                            request.status()
                    )
            );

            return ResponseEntity.ok("Status updated");

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public Transfer[] getAll() {
        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.instanceOf(Transfer[].class)
        ).join();
    }

    @GetMapping("/{id}")
    public Transfer getById(@PathVariable String id) {
        return queryGateway.query(
                new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(Transfer.class)
        ).join();
    }
}