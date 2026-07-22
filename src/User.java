import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public class User {
    @JsonProperty("id")
    private int id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("email")
    private Email email;

    public User() {
    }

    public User(int id, String name, Email email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId () { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Email getEmail() { return email; }
    public String getEmailAddress() {
        return email.getEmail();}
    public void setEmail(Email email) { this.email = email; }

    public static class Email {
        @JsonProperty("email")
        private String email;

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        @Override
        public String toString() { return email; }
    }
}