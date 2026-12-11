/**
 * Shared base class for every role. Holds the data all users have and declares
 * the methods each role must provide.
 */
public abstract class User {
    private final String userId;
    private final String name;
    private final String email;
    private String passwordHash;

    protected User(String userId, String name, String email, String passwordHash) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    /** TODO: replace with a real hashing method before submission. */
    public boolean checkPassword(String password) {
        return passwordHash.equals(password);
    }

    /** Each role returns its own role type. */
    public abstract Role getRole();

    /** Each role lists the features it can use. This is the method subclasses override. */
    public abstract java.util.List<String> getPermittedFeatures();
}
