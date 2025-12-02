package Java8_Task_08_Hometask_Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EmployeeSorting {
	private String name;
	private int age;
	private double salary;

	// Constructor, getters, and setters

	public EmployeeSorting(String name, int age, double salary) {
		this.name = name;
		this.age = age;
		this.salary = salary;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return "Employee{name='" + name + "', age=" + age + ", salary=" + salary + '}';
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<EmployeeSorting> employees = Arrays.asList(
	            new EmployeeSorting("John", 30, 50000),
	            new EmployeeSorting("Alice", 25, 60000),
	            new EmployeeSorting("Bob", 35, 55000),
	            new EmployeeSorting("David", 28, 70000)
	        );

	        // Sorting by name
	        List<EmployeeSorting> sortedByName = new ArrayList<>(employees);
	        sortedByName.sort(Comparator.comparing(EmployeeSorting::getName));
	        System.out.println("Sorted by name: " + sortedByName);

	        // Sorting by age
	        List<EmployeeSorting> sortedByAge = new ArrayList<>(employees);
	        sortedByAge.sort(Comparator.comparingInt(EmployeeSorting::getAge));
	        System.out.println("Sorted by age: " + sortedByAge);

	        // Sorting by salary
	        List<EmployeeSorting> sortedBySalary = new ArrayList<>(employees);
	        sortedBySalary.sort(Comparator.comparingDouble(EmployeeSorting::getSalary));
	        System.out.println("Sorted by salary: " + sortedBySalary);
	     employees = Arrays.asList(
	            new EmployeeSorting("John", 30, 50000),
	            new EmployeeSorting("Alice", 25, 60000),
	            new EmployeeSorting("Bob", 35, 55000),
	            new EmployeeSorting("David", 28, 70000)
	        );

	       
	    }

	}


