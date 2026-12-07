package net.essadiki.transferservice.events;

import net.essadiki.transferservice.enums.TransferStatus;
import net.essadiki.transferservice.enums.TransferType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransferCreatedEvent(
        String id,
        String beneficiaryId,
        String sourceRib,
        BigDecimal amount,
        String description,
        LocalDateTime date,
        TransferType type,
        TransferStatus status
) {}