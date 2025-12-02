package Task01_Hometask_Lambda_Expressions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortEmpDescLamda1 {
	static class Employee {
		private String name;
		private int id;

		public Employee(String name, int id) {
			this.name = name;
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public int getId() {
			return id;
		}

		@Override
		public String toString() {
			return "Employee{id=" + id + ", name='" + name + "'}";
		}
	}

	public static void main(String[] args) {

		List<Employee> employees = new ArrayList<>();
		employees.add(new Employee("nuen", 1));
		employees.add(new Employee("amxr", 2));
		employees.add(new Employee("dolly", 3));
		employees.add(new Employee("zoom", 4));
		employees.add(new Employee("yark", 5));

		Collections.sort(employees, (emp1, emp2) -> emp2.getName().compareTo(emp1.getName()));

		for (Employee employee : employees) {
			System.out.println(employee);
		}
	}

}
