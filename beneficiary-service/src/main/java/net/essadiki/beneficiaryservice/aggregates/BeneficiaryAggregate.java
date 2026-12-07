package net.essadiki.beneficiaryservice.aggregates;

import net.essadiki.beneficiaryservice.commands.CreateBeneficiaryCommand;
import net.essadiki.beneficiaryservice.events.BeneficiaryCreatedEvent;
import net.essadiki.beneficiaryservice.enums.PersonType;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;

    private String firstName;
    private String lastName;
    private String rib;
    private PersonType type;

    public BeneficiaryAggregate() {
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {

        if (!isValidRib(command.rib())) {
            throw new IllegalArgumentException("Invalid RIB");
        }

        apply(new BeneficiaryCreatedEvent(
                command.id(),
                command.firstName(),
                command.lastName(),
                command.rib(),
                command.type()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.id = event.id();
        this.firstName = event.firstName();
        this.lastName = event.lastName();
        this.rib = event.rib();
        this.type = event.type();
    }

    private boolean isValidRib(String rib) {
        return rib != null && rib.matches("\\d{24}");
    }
}