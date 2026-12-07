package net.essadiki.transferservice.commands;

import net.essadiki.transferservice.enums.TransferType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateTransferCommand(
        @TargetAggregateIdentifier String id,
        String beneficiaryId,
        String sourceRib,
        BigDecimal amount,
        String description,
        LocalDateTime date,
        TransferType type
) {}