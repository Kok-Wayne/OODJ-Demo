import java.util.List;

/**
 * TEMPLATE: Finance Officer. Fill in the TODO methods yourself.
 */
public class FinanceOfficer extends User {

    public FinanceOfficer(String userId, String name, String email, String passwordHash) {
        super(userId, name, email, passwordHash);
    }

    @Override
    public Role getRole() {
        return Role.FINANCE_OFFICER;
    }

    @Override
    public List<String> getPermittedFeatures() {
        return List.of(
                "Manage event fees",
                "Verify or reject payments",
                "Process refunds",
                "Generate financial summaries"
        );
    }

    // TODO: verifyPayment(Payment payment)
    // TODO: rejectPayment(Payment payment, String reason)
    // TODO: processRefund(Registration registration)
}
