package com.solvd.service;

import com.solvd.model.Employee;
import com.solvd.util.json.JsonUtil;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeJSONService {
    private static final String EMPLOYEES_JSON = "src/main/resources/employees.json";

    // Get all employees from JSON
    public List<Employee> getAllEmployees() {
        try {
            return JsonUtil.readList(EMPLOYEES_JSON, Employee.class);
        } catch (IOException e) {
            System.err.println("Error reading employees from JSON: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Get employee by ID
    public Employee getEmployeeById(int id) {
        List<Employee> employees = getAllEmployees();
        return employees.stream()
                .filter(emp -> emp.getEmployeeId() == id)
                .findFirst()
                .orElse(null);
    }

    // Get employees by position
    public List<Employee> getEmployeesByPosition(String position) {
        List<Employee> employees = getAllEmployees();
        return employees.stream()
                .filter(emp -> emp.getPosition().equalsIgnoreCase(position))
                .collect(Collectors.toList());
    }

    public List<Employee> getEmployeesHiredAfter(Date date) throws IOException {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        return getAllEmployees().stream()
                .filter(emp -> emp.getHireDate().after(date))
                .toList();
    }


    // Save employee data back to JSON
    public boolean saveEmployee(Employee employee) {
        List<Employee> employees = getAllEmployees();

        // Check if employee already exists (update) or is new (add)
        boolean exists = false;
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getEmployeeId() == employee.getEmployeeId()) {
                employees.set(i, employee);
                exists = true;
                break;
            }
        }

        if (!exists) {
            employees.add(employee);
        }

        // Save back to JSON file
        try {
            JsonUtil.writeValue(EMPLOYEES_JSON, employees);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving employees to JSON: " + e.getMessage());
            return false;
        }
    }

    // Print all employees
    public void printAllEmployees() {
        List<Employee> employees = getAllEmployees();
        System.out.println("=== Employees from JSON ====");
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            employees.forEach(System.out::println);
        }
    }
}
