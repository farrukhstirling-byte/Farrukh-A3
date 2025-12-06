public class NewInfo {
    protected String fullName;
    protected int registrationNumber;
    protected String email;

    /**
     * Constructor
     *
     * @param fn    Full name
     * @param rn    Registration number
     * @param email Email id
     */
    public NewInfo(String fn, int rn, String email) {
        this.fullName = fn;
        this.registrationNumber = rn;
        this.email = email;
    }

    public NewInfo() {
    }

    /**
     * @return returns the full name
     */

    public String getFullName() {
        return fullName;
    }

    /**
     * @return returns the registration no.
     */

    public int getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * @return returns the email id
     */
    public String getEmail() {
        return email;
    }
}