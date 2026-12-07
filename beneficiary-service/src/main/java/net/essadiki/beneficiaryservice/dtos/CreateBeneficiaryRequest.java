package net.essadiki.beneficiaryservice.dtos;

import net.essadiki.beneficiaryservice.enums.PersonType;

public record CreateBeneficiaryRequest(
        String firstName,
        String lastName,
        String rib,
        PersonType type
) {}