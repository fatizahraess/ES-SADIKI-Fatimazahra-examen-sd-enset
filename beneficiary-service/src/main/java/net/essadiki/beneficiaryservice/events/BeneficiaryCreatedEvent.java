package net.essadiki.beneficiaryservice.events;

import net.essadiki.beneficiaryservice.enums.PersonType;

public record BeneficiaryCreatedEvent(
        String id,
        String firstName,
        String lastName,
        String rib,
        PersonType type
) {}