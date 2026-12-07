package net.essadiki.transferservice.events;

import net.essadiki.transferservice.enums.TransferStatus;

public record TransferStatusUpdatedEvent(
        String id,
        TransferStatus status
) {}