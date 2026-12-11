import java.util.List;

/**
 * TEMPLATE: Participant. Fill in the TODO methods yourself.
 */
public class Participant extends User {

    public Participant(String userId, String name, String email, String passwordHash) {
        super(userId, name, email, passwordHash);
    }

    @Override
    public Role getRole() {
        return Role.PARTICIPANT;
    }

    @Override
    public List<String> getPermittedFeatures() {
        return List.of(
                "Search events",
                "Register for an event",
                "Withdraw a registration",
                "View payment status",
                "Submit feedback"
        );
    }

    // TODO: register(Event event)
    // TODO: withdraw(Registration registration)
    // TODO: submitFeedback(Event event, int rating, String comment)
}
