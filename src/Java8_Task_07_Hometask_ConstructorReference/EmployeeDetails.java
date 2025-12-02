package Java8_Task_07_Hometask_ConstructorReference;

@FunctionalInterface
interface EmployeeFactory {
	EmployeeDetails create(String name, String account, double salary);
	

public class EmployeeDetails {

	private String name;
	private String account;
	private double salary;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public EmployeeDetails(String name, String account, double salary) {
		super();
		this.name = name;
		this.account = account;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "EmployeeDetails: [name=" + name + ", account=" + account + ", salary=" + salary + "]";
	}

	public static void main(String[] args) {
		// use constructor reference to create employee instances
		EmployeeFactory employeeFactory = EmployeeDetails::new;

		EmployeeDetails emp1 = employeeFactory.create("john", "12998", 70900);
		EmployeeDetails emp2 = employeeFactory.create("nikil", "9984", 990000);
		System.out.println(emp1);
		System.out.println(emp2);
	}

}
}
