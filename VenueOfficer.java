import java.util.List;

/**
 * TEMPLATE: Venue Officer. Fill in the TODO methods yourself.
 */
public class VenueOfficer extends User {

    public VenueOfficer(String userId, String name, String email, String passwordHash) {
        super(userId, name, email, passwordHash);
    }

    @Override
    public Role getRole() {
        return Role.VENUE_OFFICER;
    }

    @Override
    public List<String> getPermittedFeatures() {
        return List.of(
                "Manage venues",
                "Approve or reject venue requests",
                "View venue schedule"
        );
    }

    // TODO: addVenue(Venue venue)
    // TODO: approveVenueRequest(VenueBooking booking)
    // TODO: rejectVenueRequest(VenueBooking booking, String reason)
}
