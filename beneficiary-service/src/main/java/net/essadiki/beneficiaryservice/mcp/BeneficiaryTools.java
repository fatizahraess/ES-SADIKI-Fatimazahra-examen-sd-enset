package net.essadiki.beneficiaryservice.mcp;

import lombok.RequiredArgsConstructor;
import net.essadiki.beneficiaryservice.entities.Beneficiary;
import net.essadiki.beneficiaryservice.queries.*;

import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BeneficiaryTools {

    private final QueryGateway queryGateway;

    @Tool(description = "Get all bank beneficiaries")
    public Beneficiary[] getAllBeneficiaries() {

        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.instanceOf(Beneficiary[].class)
        ).join();
    }

    @Tool(description = "Get a beneficiary by identifier")
    public Beneficiary getBeneficiaryById(String id) {

        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiary.class)
        ).join();
    }
}