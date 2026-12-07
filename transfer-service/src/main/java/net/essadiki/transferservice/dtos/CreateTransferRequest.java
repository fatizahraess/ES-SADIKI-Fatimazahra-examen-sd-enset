package net.essadiki.transferservice.dtos;

import net.essadiki.transferservice.enums.TransferType;
import java.math.BigDecimal;

public record CreateTransferRequest(
        String beneficiaryId,
        String sourceRib,
        BigDecimal amount,
        String description,
        TransferType type
) {}