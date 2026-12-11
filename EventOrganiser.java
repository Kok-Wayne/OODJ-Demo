import java.util.List;

/**
 * TEMPLATE: Event Organiser. Fill in the TODO methods yourself.
 */
public class EventOrganiser extends User {

    public EventOrganiser(String userId, String name, String email, String passwordHash) {
        super(userId, name, email, passwordHash);
    }

    @Override
    public Role getRole() {
        return Role.EVENT_ORGANISER;
    }

    @Override
    public List<String> getPermittedFeatures() {
        return List.of(
                "Create and edit event proposals",
                "Request a venue",
                "Open or close registration",
                "Record attendance",
                "Publish event updates",
                "View event feedback"
        );
    }

    // TODO: createProposal(...)
    // TODO: submitProposal(Event event)
    // TODO: requestVenue(Event event, Venue venue)
}
