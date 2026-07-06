package com.example.projappcarmaint;

public class UserData {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String lastLogin;

    public UserData(int id, String firstName, String lastName, String email, String lastLogin){
        setId(id);
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
        setLastLogin(lastLogin);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(String lastLogin) {
        this.lastLogin = lastLogin;
    }
}