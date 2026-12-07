package net.essadiki.beneficiaryservice.entities;

import jakarta.persistence.*;
import lombok.*;
import net.essadiki.beneficiaryservice.enums.PersonType;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Beneficiary {

    @Id
    private String id;

    private String firstName;
    private String lastName;
    private String rib;

    @Enumerated(EnumType.STRING)
    private PersonType type;
}