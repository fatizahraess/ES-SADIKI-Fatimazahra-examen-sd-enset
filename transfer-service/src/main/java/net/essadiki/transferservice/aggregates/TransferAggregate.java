package net.essadiki.transferservice.aggregates;

import net.essadiki.transferservice.commands.*;
import net.essadiki.transferservice.events.*;
import net.essadiki.transferservice.enums.*;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class TransferAggregate {

    @AggregateIdentifier
    private String id;

    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private LocalDateTime date;
    private TransferType type;
    private TransferStatus status;

    public TransferAggregate() {
    }

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {

        if (command.amount() == null ||
                command.amount().compareTo(
                        BigDecimal.valueOf(100)) <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than 100 DH");
        }

        if (!hasSufficientBalance(
                command.sourceRib(), command.amount())) {
            throw new IllegalArgumentException(
                    "Insufficient balance");
        }

        apply(new TransferCreatedEvent(
                command.id(),
                command.beneficiaryId(),
                command.sourceRib(),
                command.amount(),
                command.description(),
                command.date(),
                command.type(),
                TransferStatus.PENDING
        ));
    }

    @CommandHandler
    public void handle(UpdateTransferStatusCommand command) {

        if (this.status != TransferStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending transfers can change status");
        }

        if (command.status() == null ||
                command.status() == TransferStatus.PENDING) {
            throw new IllegalArgumentException(
                    "Invalid status transition");
        }

        apply(new TransferStatusUpdatedEvent(
                command.id(),
                command.status()
        ));
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.id = event.id();
        this.beneficiaryId = event.beneficiaryId();
        this.sourceRib = event.sourceRib();
        this.amount = event.amount();
        this.description = event.description();
        this.date = event.date();
        this.type = event.type();
        this.status = event.status();
    }

    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {
        this.status = event.status();
    }

    private boolean hasSufficientBalance(
            String sourceRib, BigDecimal amount) {

        BigDecimal balance = BigDecimal.valueOf(10000);

        return sourceRib != null &&
                !sourceRib.isBlank() &&
                balance.compareTo(amount) >= 0;
    }
}