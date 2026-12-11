/**
 * Tests EmailRoleResolver with the sample addresses from the brief.
 */
public class RoleDetectionDemo {
    public static void main(String[] args) {
        String[] samples = {
            "abby@mail.manager.com",
            "bob@mail.organiser.com",
            "caroline@mail.venue.com",
            "daniel@mail.finance.com",
            "rain@gmail.com",
            "bala@yahoo.com",
            "student01@university.edu.my",   // customised domain, not recognised
            "abby@mail.manager.com.evil.net", // look-alike domain, not recognised
            "no-at-sign.com",                 // invalid format
            ""                                // empty
        };

        for (String email : samples) {
            String result = EmailRoleResolver.resolve(email)
                    .map(Role::getDisplayName)
                    .orElse("NOT RECOGNISED");
            System.out.printf("%-35s -> %s%n", email, result);
        }
    }
}
