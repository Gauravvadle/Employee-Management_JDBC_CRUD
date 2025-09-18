package employee_package;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.protocol.Resultset;

public class EmployeeManagement_Impl implements EmployeeManagement {

	@Override
	public void add_employee(Employee emp) {
		String sql = "INSERT INTO Employee(id,name,salary) VALUES (?,?,?)";
		try( Connection conn = Db_connection.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql);      ) 
		{
			pstmt.setInt(1, emp.getId());
			pstmt.setString(2, emp.getName());
			pstmt.setDouble(3, emp.getSalary());
			pstmt.executeUpdate();
			System.out.println("Employee Data Added Successfully !");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	 public List<Employee> getAllEmployees() {
		List<Employee>employees =new ArrayList<Employee>();
		String sql = "SELECT * FROM Employee";
		
		try ( Connection conn = Db_connection.getConnection();
				 PreparedStatement pstmt = conn.prepareStatement(sql);  
				ResultSet rs = pstmt.executeQuery();)
		{
			while(rs.next()) {
				Employee emp = new Employee(rs.getString("name"),
						rs.getInt("id"),rs.getDouble("salary") );

				employees.add(emp);
			}
			
		} catch (Exception e) {
		e.printStackTrace();
		}
		return employees;
	}

	@Override
	public void update_employee(Employee emp) {
		 String query = "UPDATE Employee SET name = ?, salary = ? WHERE id = ?" ; 
		 PreparedStatement pstmt = null;
		 try(Connection conn = Db_connection.getConnection();){
			 pstmt = conn.prepareStatement(query);

		        // set values for the placeholders
		        pstmt.setString(1, emp.getName());   // first ? = new name
		        pstmt.setDouble(2, emp.getSalary());
		        pstmt.setInt(3, emp.getId());   // second ? = employeeId
		        
		        int rowsAffected = pstmt.executeUpdate();
		        if (rowsAffected > 0) {
		            System.out.println("Employee updated successfully with ID: " + emp.getId());
		        } else {
		            System.out.println("No Employee found with ID: " + emp.getId());
		        }
			 
		 }
		 catch(Exception e){
			 e.printStackTrace(); // print error if any
		 }
		 
		 
		 
		 
	}

	@Override
	public void remove_employee(int id) {
		String query= "DELETE FROM Employee WHERE id = ?";
		PreparedStatement pstmt = null;
		
		try (Connection conn = Db_connection.getConnection();){
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, id);
			  int rowsAffected = pstmt.executeUpdate();

		        if (rowsAffected > 0) {
		            System.out.println("Employee removed successfully with ID: " + id);
		        } else {
		            System.out.println("No Employee found with ID: " + id);
		        }
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	
}
