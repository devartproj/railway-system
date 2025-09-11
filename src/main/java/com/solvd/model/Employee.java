package com.solvd.model;

import java.sql.Date;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Employee {
    private int employeeId;
    private String firstName;
    private String lastName;
    private String position;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date hireDate;

    private double salary;
    private int stationId;

    @JsonIgnore
    private String personalNotes; // This field will be ignored during serialization/deserialization

    // Constructors
    public Employee() {}

    public Employee(int employeeId, String firstName, String lastName, String position,
                    Date hireDate, double salary, int stationId) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.hireDate = hireDate;
        this.salary = salary;
        this.stationId = stationId;
    }

    public Employee(int employeeId, String firstName, String lastName, String position, LocalDate hireDate, double salary, int stationId) {
    }

    // Getters and setters
    @JsonProperty("id")
    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public Date getHireDate() { return hireDate; }
    public void setHireDate(Date hireDate) { this.hireDate = hireDate; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public int getStationId() { return stationId; }
    public void setStationId(int stationId) { this.stationId = stationId; }

    public String getPersonalNotes() { return personalNotes; }
    public void setPersonalNotes(String personalNotes) { this.personalNotes = personalNotes; }

    @Override
    public String toString() {
        return String.format("Employee{id=%d, name='%s %s', position='%s', hireDate=%s, salary=%.2f, stationId=%d}",
                employeeId, firstName, lastName, position, hireDate, salary, stationId);
    }
}