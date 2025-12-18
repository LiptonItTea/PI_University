package generate;

import java.util.HashMap;

public class EmployeeDB {

	private HashMap<Integer, Employee> employees;

	public EmployeeDB() {
		employees = new HashMap<>();
	}

	/**
	 * 
	 * @param ssNo
	 * @param employee
	 */
	public Employee addEmployee(int ssNo, Employee employee) {
		return employees.put(ssNo, employee);
	}

	/**
	 * 
	 * @param ssNo
	 */
	public Employee removeEmployee(int ssNo) {
		return employees.remove(ssNo);
	}

	public Employee[] getAllEmployees() {
		return employees.values().toArray(new Employee[0]);
	}
}