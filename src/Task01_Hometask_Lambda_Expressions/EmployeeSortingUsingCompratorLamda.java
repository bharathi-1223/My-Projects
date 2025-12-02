package Task01_Hometask_Lambda_Expressions;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import Task01_Hometask_Lambda_Expressions.EmployeeSortingUsingComprator.Employee;

public class EmployeeSortingUsingCompratorLamda {

	public static class Employee {
		String name;
		int id;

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

		public String toString() {
			return "Employee{name:'" + name + "',id=" + id + '}';
		}
	}

	public static void main(String[] args) {
		List<Employee> employee = new ArrayList<>();
		employee.add(new Employee("john", 1));
		employee.add(new Employee("alphonse", 2));
		employee.add(new Employee("camel", 3));
		employee.add(new Employee("zephyr", 4));

		System.out.println(employee);

		Comparator<Employee> nameComparator = Comparator.comparing(Employee::getName);

		// Sort the list using the Comparator
		employee.sort(nameComparator);

		// Print the sorted list
		System.out.println("Sorted list by name: " + employee);

	}

}
