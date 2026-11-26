package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UserPOJO {
    private int id;
    private String name;
    /**
     * Your Java field is userName, but the JSON property is username.
     * Jackson typically maps Java bean properties using getter/setter names. Your getUserName() corresponds to userName, not necessarily username.
     * You have two ways to fix this:
     * Option 1 — Recommended: Rename the field and methods
     * Use username, getUsername() and setUsername().
     * Option 2 — Use Jackson annotation as below
     */
    @JsonProperty("username")
    private String userName;
    private String email;

    public UserPOJO(int id, String name, String userName, String email) {
        this.id = id;
        this.name = name;
        this.userName = userName;
        this.email = email;
    }

    public UserPOJO() {

    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }
}
