package net.essadiki.transferservice.dtos;

import net.essadiki.transferservice.enums.TransferStatus;

public record UpdateTransferStatusRequest(
        TransferStatus status
) {}