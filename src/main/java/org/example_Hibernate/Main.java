
import com.sahiba.employeedb.Employee;
import com.sahiba.employeedb.EmployeeDAO;
import com.sahiba.employeedb.DBConnection;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add  2.View all  3.View by id  4.Update  5.Delete  6.Exit");
            System.out.print("Choice: ");
            int choice;
            if (!sc.hasNextInt()) { sc.nextLine(); System.out.println("Invalid."); continue; }
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Position: "); String pos = sc.nextLine();
                    System.out.print("Salary: "); double salary = sc.nextDouble(); sc.nextLine();
                    Employee e = new Employee(0, name, pos, salary);
                    int id = dao.addEmployee(e);
                    System.out.println(id > 0 ? "Added id=" + id : "Add failed");
                }
                case 2 -> {
                    List<Employee> list = dao.getAllEmployees();
                    if (list.isEmpty()) System.out.println("No employees.");
                    else list.forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                    Employee r = dao.getEmployeeById(id);
                    System.out.println(r == null ? "Not found" : r);
                }
                case 4 -> {
                    System.out.print("ID to update: "); int id = sc.nextInt(); sc.nextLine();
                    Employee u = dao.getEmployeeById(id);
                    if (u == null) { System.out.println("Not found"); break; }
                    System.out.print("New name [" + u.getName() + "]: "); String nn = sc.nextLine(); if (!nn.isBlank()) u.setName(nn);
                    System.out.print("New dept [" + u.getPosition() + "]: "); String nd = sc.nextLine(); if (!nd.isBlank()) u.setPosition(nd);
                    System.out.print("New salary [" + u.getSalary() + "]: "); String ns = sc.nextLine(); if (!ns.isBlank()) u.setSalary(Double.parseDouble(ns));
                    System.out.println(dao.updateEmployee(u) ? "Updated" : "Update failed");
                }
                case 5 -> {
                    System.out.print("ID to delete: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.println(dao.deleteEmployee(id) ? "Deleted" : "Delete failed");
                }
                case 6 -> { sc.close(); System.out.println("Exit."); return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
