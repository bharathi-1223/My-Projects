package Task01_Hometask_Lambda_Expressions;

import java.util.Comparator;
import java.util.TreeMap;

public class SortEmpDesc {

	public static class Employee {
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

		Comparator<Employee> descendingOrderComparator = new Comparator<Employee>() {
			@Override
			public int compare(Employee emp1, Employee emp2) {
				return emp2.getName().compareTo(emp1.getName()); // Compare names in reverse order
			}
		};

		TreeMap<Employee, Integer> treeMap = new TreeMap<>(descendingOrderComparator);

		treeMap.put(new Employee("John", 1), 1000);
		treeMap.put(new Employee("Alice", 2), 2000);
		treeMap.put(new Employee("Bob", 3), 1500);
		treeMap.put(new Employee("Charlie", 4), 1800);
		treeMap.put(new Employee("Dave", 5), 1700);

		for (Employee employee : treeMap.keySet()) {
			System.out.println(employee + ", Salary: " + treeMap.get(employee));
		}
	}
}
