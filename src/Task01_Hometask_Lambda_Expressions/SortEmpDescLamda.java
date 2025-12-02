package Task01_Hometask_Lambda_Expressions;

import java.util.TreeMap;

public class SortEmpDescLamda {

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

		TreeMap<Employee, Integer> treeMap = new TreeMap<>((emp1, emp2) -> emp2.getName().compareTo(emp1.getName()));

		treeMap.put(new Employee("John", 1), 1000);
		treeMap.put(new Employee("zephyr", 2), 2000);
		treeMap.put(new Employee("domb", 3), 1500);
		treeMap.put(new Employee("clave", 4), 1800);
		treeMap.put(new Employee("dunil", 5), 1700);

		for (Employee employee : treeMap.keySet()) {
			System.out.println(employee + ", Salary: " + treeMap.get(employee));
		}
	}

}
