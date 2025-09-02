package model;
import java.sql.SQLException;
import java.util.*;

public class EmployeeController {
    private EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(String name, String dept, double salary) throws SQLException {
        dao.addEmployee(new Employee(name, dept, salary));
    }

    public List<Employee> getAllEmployees() throws SQLException {
        return dao.getAllEmployees();
    }

    public void updateEmployee(int id, String name, String dept, double salary) throws SQLException {
        dao.updateEmployee(new Employee(id, name, dept, salary));
    }

    public void deleteEmployee(int id) throws SQLException {
        dao.deleteEmployee(id);
    }

    public List<Employee> searchByDepartment(String dept) throws SQLException {
        return dao.searchByDepartment(dept);
    }

    public List<Employee> sortBySalary() throws SQLException {
        return dao.sortBySalary();
    }
}
