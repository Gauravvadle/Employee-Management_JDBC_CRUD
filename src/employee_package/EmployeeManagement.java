package employee_package;

import java.util.List;

public interface EmployeeManagement {
public void add_employee(Employee emp);
public List<Employee> getAllEmployees();
public void update_employee(Employee emp);
public void remove_employee(int id);

}
