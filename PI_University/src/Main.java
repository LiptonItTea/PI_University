import generate.AdministrativeEmployee;
import generate.Employee;
import generate.EmployeeDB;
import generate.Faculty;

public class Main {
    public static void main(String[] args) {
        Faculty faculty = new Faculty();
        faculty.setName("CSF");

        EmployeeDB db = new EmployeeDB();

        Employee e1 = new AdministrativeEmployee(); e1.setName("John Doe"); e1.setSsNo(123123352);; e1.setEmail("john_doe@example.com");
        Employee e2 = new AdministrativeEmployee(); e2.setName("Jane Doe"); e2.setSsNo(987987978);; e2.setEmail("jane_doe@example.com");
        Employee e3 = new AdministrativeEmployee(); e3.setName("Shigashigata Shlyopske"); e3.setSsNo(768687678);; e3.setEmail("dasha@example.com");

        faculty.addEmployee(db, e1.getSsNo(), e1);
        faculty.addEmployee(db, e2.getSsNo(), e2);
        faculty.addEmployee(db, e3.getSsNo(), e3);

        System.out.println("Faculty " + faculty.getName());
        for (Employee e : faculty.getAllEmployees(db)) {
            System.out.println(e.getSsNo() + " " + e.getName() + " " + e.getEmail());
        }
    }
}