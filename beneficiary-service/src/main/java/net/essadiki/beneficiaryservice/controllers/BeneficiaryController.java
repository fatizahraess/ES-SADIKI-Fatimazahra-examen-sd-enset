package net.essadiki.beneficiaryservice.controllers;

import lombok.RequiredArgsConstructor;
import net.essadiki.beneficiaryservice.commands.CreateBeneficiaryCommand;
import net.essadiki.beneficiaryservice.dtos.CreateBeneficiaryRequest;
import net.essadiki.beneficiaryservice.entities.Beneficiary;
import net.essadiki.beneficiaryservice.queries.*;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryController {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    @PostMapping
    public ResponseEntity<?> create(
            @RequestBody CreateBeneficiaryRequest request) {

        String id = UUID.randomUUID().toString();

        try {
            commandGateway.sendAndWait(
                    new CreateBeneficiaryCommand(
                            id,
                            request.firstName(),
                            request.lastName(),
                            request.rib(),
                            request.type()
                    )
            );

            return ResponseEntity.status(201).body(id);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<Beneficiary> getAll() {
        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiary.class)
        ).join();
    }

    @GetMapping("/{id}")
    public Beneficiary getById(@PathVariable String id) {
        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiary.class)
        ).join();
    }
}