package Java8_Task_08_Hometask_Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeDetails {

	private String name;
	private int age;
	private String department;
	private double salary;

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getDepartment() {
		return department;
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return "FilterEmployeeDetails [name=" + name + ", age=" + age + ", department=" + department + ", salary="
				+ salary + "]";
	}

	public EmployeeDetails(String name, int age, String department, double salary) {
		super();
		this.name = name;
		this.age = age;
		this.department = department;
		this.salary = salary;
	}

	public static void main(String[] args) {

		List<EmployeeDetails> employees = Arrays.asList(new EmployeeDetails("Mist", 21, "ECE", 98000),
				new EmployeeDetails("boom", 34, "ECE", 78000), new EmployeeDetails("camel", 23, "CIVIL", 66700));
		List<String> EmployeeNames = employees.stream().filter(e -> "ECE".equals(e.getDepartment()))
				                    .sorted((e2, e1) -> Double.compare(e2.getSalary(), e1.getSalary())).map(EmployeeDetails::getName)
				                    .collect(Collectors.toList());

		System.out.println("ECE Employess sorted by salary in descending order: " + EmployeeNames);

	}

}
