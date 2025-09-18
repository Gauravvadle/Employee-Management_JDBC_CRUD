package employee_package;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeManagement empService = new EmployeeManagement_Impl();

        while (true) {
            System.out.println("\n========= Employee Management System =========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Remove Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: // Add employee
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Employee Salary: ");
                    double salary = sc.nextDouble();

                    Employee emp = new Employee(name, id, salary);
                    empService.add_employee(emp);
                    break;

                case 2: // View all employ
                	List<Employee> employees = new ArrayList<Employee>();
                  employees = empService.getAllEmployees();
                    System.out.println("\n--- Employee List ---");
                    for (Employee e : employees) {
                        System.out.println("ID: " + e.getId() + 
                                           ", Name: " + e.getName() + 
                                           ", Salary: " + e.getSalary());
                    }
                    break;

                case 3: // Update employee
                	System.out.print("Enter Employee ID to update: ");
                    int updateId = sc.nextInt();

                    // First check if employee exists
                    Employee employeeToUpdate = null;
                    for (Employee e : empService.getAllEmployees()) {
                        if (e.getId() == updateId) {
                            employeeToUpdate = e;
                            break;
                        }
                    }

                    if (employeeToUpdate == null) {
                        System.out.println("No employee found with ID: " + updateId);
                        break;
                    }

                    System.out.print("Enter Updated Salary: ");
                    double updateSalary = sc.nextDouble();

                    // create new Employee object with updated salary
                    Employee updatedEmp = new Employee(null, 0, 0);
                    updatedEmp.setId(updateId);
                    updatedEmp.setName(employeeToUpdate.getName()); // keep old name
                    updatedEmp.setSalary(updateSalary);             // update new salary

                    empService.update_employee(updatedEmp);
                    break;
                    

                case 4: // Remove employee
                    System.out.print("Enter Employee ID to remove: ");
                    int removeId = sc.nextInt();
                    empService.remove_employee(removeId);
                    break;

                case 5: // Exit
                    System.out.println("Exiting Employee Management System. Goodbye!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
	
	
}
