
import java.util.ArrayList;
import java.util.LinkedHashMap;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Janice
 */
public interface EmployeeADT {
    void insertRecord(Employee emp);
    boolean deleteRecord(String employeeId);
    Employee searchByIdOrName(String keyword);
    void display();
    ArrayList<Employee> getAllEmployees();
    ArrayList<Employee> getAllEmployeesReverse();
    int getEmployeeCount();
    Employee getFirstEmployee();
    Employee getLastEmployee();
    LinkedHashMap<String, Integer> getDepartmentSummary();
    boolean isDuplicateId(String id);
    boolean isDuplicateName(String name);
}
