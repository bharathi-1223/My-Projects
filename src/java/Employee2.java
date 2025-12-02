package java;

import java.util.ArrayList;
import java.util.List;

public class Employee2 {
     

	public static void main(String[] args) {
		
		
		List<Employee> emp=new ArrayList<>();
		emp.add(new Employee(1, "name1", 500.00));
		emp.add(new Employee(2, "name2", 90.00));
		emp.add(new Employee(3, "name3", 89.00));
		
//		Person p= new Person();
//		
//		p.age=34;
//		p.name="name";
//		System.out.println(p.age);
//		System.out.println(p.name);
//		
//		Person p2= new Employee(1, "name2", 88.00);
//		
//		System.out.println(p2.age);
//		System.out.println(p2.name);
		//System.out.println(p2.);
		
		Employee emp1= (Employee) new Person();
		emp1.age=1;
		emp1.name="name3";
		System.out.println(emp1.age);
		System.out.println(emp1.name);
		
		
		
		
		

	}

}
