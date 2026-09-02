package pl.ffWorkApp.domain;

abstract public class User {
    private String email;
    private String displayName;
    private long userId;
    private static long nextId = 1;

    public User(String email, String displayName) {
        this.email = email;
        this.displayName = displayName;
        this.userId = nextId++;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        validateEmail(email);
        this.email = email;
    }

    private void validateEmail(String email) {
        if (email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            this.email = email;
        } else {
            throw new IllegalArgumentException("Email Incorrect!");
        }
    }

    public String getDisplayName() {
        return displayName;
    }

    public long getUserID() {
        return userId;
    }
}