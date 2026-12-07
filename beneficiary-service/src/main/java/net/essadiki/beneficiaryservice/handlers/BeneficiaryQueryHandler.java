package net.essadiki.beneficiaryservice.handlers;

import lombok.RequiredArgsConstructor;
import net.essadiki.beneficiaryservice.entities.Beneficiary;
import net.essadiki.beneficiaryservice.queries.*;
import net.essadiki.beneficiaryservice.repositories.BeneficiaryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BeneficiaryQueryHandler {

    private final BeneficiaryRepository repository;

    @QueryHandler
    public List<Beneficiary> handle(GetAllBeneficiariesQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Beneficiary handle(GetBeneficiaryByIdQuery query) {
        return repository.findById(query.id())
                .orElseThrow(() ->
                        new IllegalArgumentException("Beneficiary not found"));
    }
}