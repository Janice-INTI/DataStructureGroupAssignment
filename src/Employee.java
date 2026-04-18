/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Janice
 */
public class Employee {
    
    String id;
    String name;
    String department;
    String jobTitle;
    double salary;

    Employee(String id, String name, String department, String jobTitle, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }
    
    @Override
    public String toString() {
        return id + " | " + name + " | " + department + " | " + jobTitle + " | " + salary;
    }
}
