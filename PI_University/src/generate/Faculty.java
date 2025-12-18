package generate;

public class Faculty {

	public Employee dean;
	private String name;

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Faculty() {
	}

	/**
	 * 
	 * @param db
	 * @param ssNo
	 */
	public Employee removeEmployee(EmployeeDB db, int ssNo) {
		return db.removeEmployee(ssNo);
	}

	/**
	 * 
	 * @param db
	 */
	public Employee[] getAllEmployees(EmployeeDB db) {
		return db.getAllEmployees();
	}

	/**
	 * 
	 * @param db
	 * @param ssNo
	 * @param employee
	 */
	public Employee addEmployee(EmployeeDB db, int ssNo, Employee employee) {
		return db.addEmployee(ssNo, employee);
	}
}