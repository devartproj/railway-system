package com.solvd.model;

import java.sql.Date;

public class Employee {
    private int employeeId;
    private String firstName;
    private String lastName;
    private String position;
    private Date hireDate;
    private double salary;
    private int stationId;

    // Constructors, getters, setters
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

    // Getters and setters...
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

    @Override
    public String toString() {
        return String.format("Employee{id=%d, name='%s %s', position='%s', salary=%.2f}",
                employeeId, firstName, lastName, position, salary);
    }
}