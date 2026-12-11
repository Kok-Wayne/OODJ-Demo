/**
 * The five roles in CEVMS. Each role maps to one login domain (or the public participant domains).
 */
public enum Role {
    EVENT_MANAGER("Event Manager"),
    EVENT_ORGANISER("Event Organiser"),
    VENUE_OFFICER("Venue Officer"),
    FINANCE_OFFICER("Finance Officer"),
    PARTICIPANT("Participant");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
