package com.solvd.model;

import java.sql.Date;

public class Passenger {
    private int passengerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Date dateOfBirth;

    // Constructors, getters, setters
    public Passenger() {}

    public Passenger(int passengerId, String firstName, String lastName, String email,
                     String phone, Date dateOfBirth) {
        this.passengerId = passengerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
    }

    // Getters and setters...
    public int getPassengerId() { return passengerId; }
    public void setPassengerId(int passengerId) { this.passengerId = passengerId; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Date getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    @Override
    public String toString() {
        return String.format("Passenger{id=%d, name='%s %s', email='%s'}",
                passengerId, firstName, lastName, email);
    }
}
