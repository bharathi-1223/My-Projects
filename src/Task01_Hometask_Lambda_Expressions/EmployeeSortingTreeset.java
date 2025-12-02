package Task01_Hometask_Lambda_Expressions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import Task01_Hometask_Lambda_Expressions.EmployeeSortingUsingComprator.Employee;

public class EmployeeSortingTreeset {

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

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Set<Employee> employee = new TreeSet<>((e1, e2) -> e1.getName().compareTo(e2.getName()));
			employee.add(new Employee("john", 1));
			employee.add(new Employee("alphonse", 2));
			employee.add(new Employee("camel", 3));
			employee.add(new Employee("zephyr", 4));

			System.out.println(employee);
		}

	}
}
