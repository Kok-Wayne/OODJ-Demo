import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Central place that decides the role of a user from the domain part of their email.
 * The text before the @ is ignored, so abby@mail.manager.com and anything@mail.manager.com
 * both resolve to EVENT_MANAGER.
 *
 * Domains are compared exactly (after lowercasing), so look-alike domains such as
 * mail.manager.com.evil.net are NOT matched.
 */
public final class EmailRoleResolver {

    /** Official staff domains, one per role. */
    private static final Map<String, Role> STAFF_DOMAINS = Map.of(
            "mail.manager.com", Role.EVENT_MANAGER,
            "mail.organiser.com", Role.EVENT_ORGANISER,
            "mail.venue.com", Role.VENUE_OFFICER,
            "mail.finance.com", Role.FINANCE_OFFICER
    );

    /** Public email providers anyone can sign up to. These are participants. */
    private static final Set<String> PUBLIC_DOMAINS = Set.of(
            "gmail.com",
            "yahoo.com",
            "outlook.com",
            "hotmail.com",
            "live.com",
            "icloud.com",
            "proton.me",
            "protonmail.com"
    );

    private EmailRoleResolver() {
        // utility class, no objects
    }

    /**
     * Returns the role for an email address, or an empty Optional if the domain is not recognised
     * (for example, a customised university domain or a typo).
     */
    public static Optional<Role> resolve(String email) {
        String domain = extractDomain(email);
        if (domain == null) {
            return Optional.empty();
        }
        if (STAFF_DOMAINS.containsKey(domain)) {
            return Optional.of(STAFF_DOMAINS.get(domain));
        }
        if (PUBLIC_DOMAINS.contains(domain)) {
            return Optional.of(Role.PARTICIPANT);
        }
        return Optional.empty();
    }

    /**
     * Returns the domain part after the last @, lowercased and trimmed, or null if the email is not usable.
     */
    static String extractDomain(String email) {
        if (email == null) {
            return null;
        }
        String value = email.trim().toLowerCase();
        int at = value.lastIndexOf('@');
        // require something before the @ and something after it
        if (at <= 0 || at == value.length() - 1) {
            return null;
        }
        return value.substring(at + 1);
    }
}
