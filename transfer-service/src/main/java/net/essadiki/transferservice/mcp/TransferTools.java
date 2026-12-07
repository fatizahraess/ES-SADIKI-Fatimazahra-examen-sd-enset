package net.essadiki.transferservice.mcp;

import lombok.RequiredArgsConstructor;
import net.essadiki.transferservice.entities.Transfer;
import net.essadiki.transferservice.queries.*;

import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransferTools {

    private final QueryGateway queryGateway;

    @Tool(description = "Get all bank transfers")
    public Transfer[] getAllTransfers() {

        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.instanceOf(Transfer[].class)
        ).join();
    }

    @Tool(description = "Get a bank transfer by identifier")
    public Transfer getTransferById(String id) {

        return queryGateway.query(
                new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(Transfer.class)
        ).join();
    }
}