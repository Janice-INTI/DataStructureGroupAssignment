/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.LinkedHashMap;
/**
 *
 * @author Janice
 */
public class EmployeeCircularList implements EmployeeADT {

  class Node {
    Employee data;
    Node next;

    Node(Employee data) {
      this.data = data;
    }
  }

  Node head = null;
  Node tail = null;

  // INSERT SORTED BY NAME
  @Override
  public void insertRecord(Employee emp) {

    Node newNode = new Node(emp);

    // first node
    if (head == null) {
      head = tail = newNode;
      newNode.next = head;
      return;
    }

    // insert before head (sorted)
    if (emp.name.compareToIgnoreCase(head.data.name) < 0) {
      newNode.next = head;
      head = newNode;
      tail.next = head;
      return;
    }

    Node current = head;

    // find sorted position
    while (current.next != head &&
      emp.name.compareToIgnoreCase(current.next.data.name) > 0) {
      current = current.next;
    }

    newNode.next = current.next;
    current.next = newNode;

    // update tail
    if (current == tail)
      tail = newNode;
  }

  @Override
  public boolean deleteRecord(String employeeId) {

    if (head == null) {
      System.out.println("List empty");
      return false;
    }

    Node current = head;
    Node prev = null;

    // delete first node
    if (head.data.id.equalsIgnoreCase(employeeId)) {

      if (head == tail) {
        head = tail = null;
        return true;
      }

      head = head.next;
      tail.next = head;

      System.out.println("First node deleted");
      return true;
    }

    do {
      prev = current;
      current = current.next;

      if (current.data.id.equalsIgnoreCase(employeeId)) {

        prev.next = current.next;

        if (current == tail)
          tail = prev;

        System.out.println("Record deleted");
        return true;
      }

    } while (current != head);

    System.out.println("Record not found");
    return false;
  }

  @Override
  public Employee searchByIdOrName(String keyword) {

    if (head == null) return null;

    Node temp = head;

    do {
      Employee e = temp.data;

      if (String.valueOf(e.id).equalsIgnoreCase(keyword) ||
        e.name.equalsIgnoreCase(keyword)) {
        return e;
      }

      temp = temp.next;

    } while (temp != head);

    return null;
  }

  @Override
  public void display() {

    if (head == null) {
      System.out.println("List empty");
      return;
    }

    Node temp = head;

    do {
      System.out.println(temp.data);
      temp = temp.next;
    } while (temp != head);
  }

  @Override
  public ArrayList < Employee > getAllEmployees() {

    ArrayList < Employee > listData = new ArrayList < > ();

    if (head == null) return listData;

    Node temp = head;

    do {
      listData.add(temp.data);
      temp = temp.next;
    } while (temp != head);

    return listData;
  }

  @Override
  public ArrayList < Employee > getAllEmployeesReverse() {

    ArrayList < Employee > reverseList = new ArrayList < > ();
    ArrayList < Employee > listData = getAllEmployees();

    for (int i = listData.size() - 1; i >= 0; i--) {
      reverseList.add(listData.get(i));
    }

    return reverseList;
  }

  @Override
  public int getEmployeeCount() {
    return getAllEmployees().size();
  }

  @Override
  public Employee getFirstEmployee() {

    if (head == null) return null;

    return head.data;
  }

  @Override
  public Employee getLastEmployee() {

    if (tail == null) return null;

    return tail.data;
  }

  @Override
  public LinkedHashMap < String, Integer > getDepartmentSummary() {

    LinkedHashMap < String, Integer > summary = new LinkedHashMap < > ();

    if (head == null) return summary;

    Node temp = head;

    do {
      String dept = temp.data.department;
      summary.put(dept, summary.getOrDefault(dept, 0) + 1);
      temp = temp.next;
    } while (temp != head);

    return summary;
  }

  @Override
  public boolean isDuplicateId(String id) {

    if (head == null) return false;

    Node temp = head;

    do {
      if (temp.data.id.equals(id))
        return true;

      temp = temp.next;

    } while (temp != head);

    return false;
  }
  @Override
  public boolean isDuplicateName(String name) {

    if (head == null) return false;

    Node temp = head;

    do {
      if (temp.data.name.equalsIgnoreCase(name))
        return true;

      temp = temp.next;

    } while (temp != head);

    return false;
  }
}