/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.LinkedHashMap;
/**
 *
 * @author Janice
 */
public class EmployeeUI extends JFrame {
  EmployeeADT list = new EmployeeCircularList();

  JTextField txtId, txtName, txtDept, txtJob, txtSalary, txtDeleteId;
  DefaultTableModel model;
  JTextArea txtReport;

  public EmployeeUI() {

    setTitle("Employee System (Circular Linked List ADT)");
    setSize(850, 500);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    JTabbedPane tab = new JTabbedPane();

    tab.add("Insert", insertPanel());
    tab.add("Delete", deletePanel());
    tab.add("Search/ View All", tablePanel());
    tab.add("Reports", reportPanel());

    add(tab);

    setVisible(true);
  }

  // ===================== INSERT TAB =====================
  private JPanel insertPanel() {

    JPanel p = new JPanel();
    p.setLayout(null);

    txtId = new JTextField();
    txtName = new JTextField();
    txtDept = new JTextField();
    txtJob = new JTextField();
    txtSalary = new JTextField();

    JButton insert = new JButton("Insert");

    txtId.setBounds(120, 30, 150, 25);
    txtName.setBounds(120, 70, 150, 25);
    txtDept.setBounds(120, 110, 150, 25);
    txtJob.setBounds(120, 150, 150, 25);
    txtSalary.setBounds(120, 190, 150, 25);

    insert.setBounds(120, 240, 100, 30);

    p.add(new JLabel("ID")).setBounds(30, 30, 100, 25);
    p.add(new JLabel("Name")).setBounds(30, 70, 100, 25);
    p.add(new JLabel("Department")).setBounds(30, 110, 100, 25);
    p.add(new JLabel("Job Title")).setBounds(30, 150, 100, 25);
    p.add(new JLabel("Salary")).setBounds(30, 190, 100, 25);

    p.add(txtId);
    p.add(txtName);
    p.add(txtDept);
    p.add(txtJob);
    p.add(txtSalary);
    p.add(insert);

    insert.addActionListener(e -> insert());

    return p;
  }

  // ===================== DELETE TAB =====================
  private JPanel deletePanel() {

    JPanel p = new JPanel();
    p.setLayout(null);

    txtDeleteId = new JTextField();

    JButton del = new JButton("Delete");

    txtDeleteId.setBounds(150, 50, 150, 30);
    del.setBounds(150, 100, 100, 30);

    p.add(new JLabel("Employee ID")).setBounds(30, 50, 120, 30);
    p.add(txtDeleteId);
    p.add(del);

    del.addActionListener(e -> delete());

    return p;
  }

  // ===================== TABLE TAB =====================
  private JPanel tablePanel() {

    JPanel p = new JPanel(new BorderLayout());

    model = new DefaultTableModel();
    model.setColumnIdentifiers(new String[] {
      "ID",
      "Name",
      "Dept",
      "Job",
      "Salary"
    });

    JTable table = new JTable(model);

    // ================= TOP SEARCH PANEL =================
    JPanel top = new JPanel();

    JTextField txtSearch = new JTextField(15);
    JButton btnSearch = new JButton("Search");
    JButton refresh = new JButton("Refresh");
    JButton reverseView = new JButton("Reverse View");

    top.add(new JLabel("Search (ID / Name):"));
    top.add(txtSearch);
    top.add(btnSearch);
    top.add(refresh);
    top.add(reverseView);

    // ================= SEARCH ACTION =================
    btnSearch.addActionListener(e -> {

      String keyword = txtSearch.getText().trim();

      if (keyword.isEmpty()) {
        showDialog("Enter ID or Name");
        return;
      }

      Employee emp = list.searchByIdOrName(keyword);

      if (emp == null) {
        showDialog("Record not found");
        return;
      }

      // highlight row in table
      for (int i = 0; i < model.getRowCount(); i++) {

        String id = model.getValueAt(i, 0).toString();
        String name = model.getValueAt(i, 1).toString();

        if (String.valueOf(emp.id).equals(id) ||
          emp.name.equalsIgnoreCase(name)) {

          table.setRowSelectionInterval(i, i);
          table.scrollRectToVisible(table.getCellRect(i, 0, true));
          break;
        }
      }

      showDialog("Found: " + emp.name);
    });

    // ================= REFRESH ACTION =================
    refresh.addActionListener(e -> refreshTable());

    // ================= REVERSE ACTION =================
    reverseView.addActionListener(e -> refreshTableReverse());

    // ================= ADD COMPONENTS =================
    p.add(top, BorderLayout.NORTH);
    p.add(new JScrollPane(table), BorderLayout.CENTER);

    return p;
  }

  // ===================== REPORT TAB =====================
  private JPanel reportPanel() {

    JPanel p = new JPanel(new BorderLayout(10, 10));
    JPanel top = new JPanel();

    JButton btnGenerate = new JButton("Generate Report");
    top.add(btnGenerate);

    txtReport = new JTextArea();
    txtReport.setEditable(false);
    txtReport.setFont(new Font("Monospaced", Font.PLAIN, 13));

    btnGenerate.addActionListener(e -> generateReport());

    p.add(top, BorderLayout.NORTH);
    p.add(new JScrollPane(txtReport), BorderLayout.CENTER);

    return p;
  }

  // ===================== ACTIONS =====================
  void insert() {

    try {
      String id = txtId.getText().trim();
      String name = txtName.getText().trim();
      String dept = txtDept.getText().trim();
      String job = txtJob.getText().trim();
      String salaryText = txtSalary.getText().trim();

      // 1. prevent empty input
      if (id.isEmpty() || name.isEmpty() || dept.isEmpty() ||
        job.isEmpty() || salaryText.isEmpty()) {
        showDialog("All fields are required");
        return;
      }

      double salary = Double.parseDouble(salaryText);

      // 2. check duplicate (ID)
      if (list.isDuplicateId(id)) {
        showDialog("Duplicate ID not allowed");
        return;
      }

      /* if (list.isDuplicateName(name)) {
           showDialog("Duplicate Name not allowed");
           return;
       }*/

      Employee e = new Employee(id, name, dept, job, salary);

      list.insertRecord(e);

      refreshTable();

      showDialog("Inserted successfully");

    } catch (NumberFormatException ex) {
      showDialog("Salary must be a number");
    }
  }

  void delete() {

    try {
      String id = txtDeleteId.getText();

      if (list.deleteRecord(id))
      {
        refreshTable();
        showDialog("Deleted");
      }
      else
        showDialog("Not found");

    } catch (Exception e) {
      showDialog("Invalid ID");
    }
  }

  void refreshTable() {

    model.setRowCount(0);

    for (Employee e: list.getAllEmployees()) {

      model.addRow(new Object[] {
        e.id, e.name, e.department, e.jobTitle, e.salary
      });
    }
  }

  void refreshTableReverse() {

    model.setRowCount(0);

    for (Employee e: list.getAllEmployeesReverse()) {

      model.addRow(new Object[] {
        e.id, e.name, e.department, e.jobTitle, e.salary
      });
    }
  }

  void generateReport() {

    StringBuilder sb = new StringBuilder();
    sb.append("Employee Report\n");
    sb.append("==============================\n");
    sb.append("Total Number of Employees: ").append(list.getEmployeeCount()).append("\n\n");

    Employee first = list.getFirstEmployee();
    Employee last = list.getLastEmployee();

    sb.append("First Record:\n");
    sb.append(first == null ? "-\n\n" : first.toString() + "\n\n");

    sb.append("Last Record:\n");
    sb.append(last == null ? "-\n\n" : last.toString() + "\n\n");

    sb.append("Department Summary:\n");
    LinkedHashMap < String, Integer > summary = list.getDepartmentSummary();

    if (summary.isEmpty()) {
      sb.append("-\n");
    } else {
      for (String dept: summary.keySet()) {
        sb.append(dept).append(": ").append(summary.get(dept)).append("\n");
      }
    }

    txtReport.setText(sb.toString());
  }

  void showDialog(String msg) {

    JDialog d = new JDialog(this, "Message", true);
    d.setSize(320, 160);
    d.setLayout(new BorderLayout(10, 10));
    d.setLocationRelativeTo(this);

    // message label (bigger + padding)
    JLabel l = new JLabel(msg, SwingConstants.CENTER);
    l.setFont(new Font("Arial", Font.PLAIN, 14));

    // button
    JButton ok = new JButton("OK");
    ok.setFocusPainted(false);
    ok.setPreferredSize(new Dimension(80, 30));

    ok.addActionListener(e -> d.dispose());

    // center panel for spacing
    JPanel center = new JPanel(new BorderLayout());
    center.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    center.add(l, BorderLayout.CENTER);

    // bottom panel for button
    JPanel bottom = new JPanel();
    bottom.add(ok);

    d.add(center, BorderLayout.CENTER);
    d.add(bottom, BorderLayout.SOUTH);

    d.getRootPane().setDefaultButton(ok); // Enter key support

    d.setVisible(true);
  }

}