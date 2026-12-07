package net.essadiki.beneficiaryservice.commands;

import net.essadiki.beneficiaryservice.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateBeneficiaryCommand(
        @TargetAggregateIdentifier String id,
        String firstName,
        String lastName,
        String rib,
        PersonType type
) {}