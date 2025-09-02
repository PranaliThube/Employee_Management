package model;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        EmployeeController controller = new EmployeeController();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search by Department");
            System.out.println("6. Sort by Salary");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();
                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();
                        controller.addEmployee(name, dept, salary);
                        System.out.println("Employee added!");
                        break;

                    case 2:
                        List<Employee> employees = controller.getAllEmployees();
                        employees.forEach(System.out::println);
                        break;

                    case 3:
                        System.out.print("Enter Employee ID to Update: ");
                        int id = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter New Name: ");
                        name = sc.nextLine();
                        System.out.print("Enter New Department: ");
                        dept = sc.nextLine();
                        System.out.print("Enter New Salary: ");
                        salary = sc.nextDouble();
                        controller.updateEmployee(id, name, dept, salary);
                        System.out.println("Employee updated!");
                        break;

                    case 4:
                        System.out.print("Enter Employee ID to Delete: ");
                        id = sc.nextInt();
                        controller.deleteEmployee(id);
                        System.out.println("Employee deleted!");
                        break;

                    case 5:
                        System.out.print("Enter Department: ");
                        dept = sc.nextLine();
                        List<Employee> deptList = controller.searchByDepartment(dept);
                        deptList.forEach(System.out::println);
                        break;

                    case 6:
                        List<Employee> sorted = controller.sortBySalary();
                        sorted.forEach(System.out::println);
                        break;

                    case 0:
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
