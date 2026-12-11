import java.util.List;

/**
 * TEMPLATE: Event Manager. Fill in the TODO methods yourself.
 */
public class EventManager extends User {

    public EventManager(String userId, String name, String email, String passwordHash) {
        super(userId, name, email, passwordHash);
    }

    @Override
    public Role getRole() {
        return Role.EVENT_MANAGER;
    }

    @Override
    public List<String> getPermittedFeatures() {
        return List.of(
                "Manage organiser accounts",
                "Review event proposals",
                "Approve or reject events",
                "Manage event categories and capacity policies",
                "View event status and attendance trends"
        );
    }

    // TODO: approveEvent(Event event, String remarks)
    // TODO: rejectEvent(Event event, String remarks)
    // TODO: manageCategories()
}
