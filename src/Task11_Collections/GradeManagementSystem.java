package Task11_Collections;

import java.util.ArrayList;
import java.util.TreeMap;

public class GradeManagementSystem {
	private TreeMap<Integer, Student> students;

	public GradeManagementSystem() {
		students = new TreeMap<>();
	}

	public void addStudent(int id, String name, ArrayList<Double> grades) {
		students.put(id, new Student(name, grades));
	}

	public void updateGrades(int id, ArrayList<Double> newGrades) {
		Student student = students.get(id);
		if (student != null) {
			student.setGrades(newGrades);
		} else {
			System.out.println("Student with ID " + id + " not found.");
		}
	}

	public double getAverageGrade(int id) {
		Student student = students.get(id);
		if (student != null) {
			return student.calculateAverageGrade();
		} else {
			System.out.println("Student with ID " + id + " not found.");
			return -1;
		}
	}

	public static void main(String[] args) {
		GradeManagementSystem system = new GradeManagementSystem();

		ArrayList<Double> aliceGrades = new ArrayList<>();
		aliceGrades.add(70.0);
		aliceGrades.add(92.0);
		aliceGrades.add(79.0);
		aliceGrades.add(66.0);

		ArrayList<Double> bobGrades = new ArrayList<>();
		bobGrades.add(81.0);
		bobGrades.add(88.0);
		bobGrades.add(78.0);

		system.addStudent(1, "Alice", aliceGrades);
		system.addStudent(2, "Bob", bobGrades);

		ArrayList<Double> newAliceGrades = new ArrayList<>();
		newAliceGrades.add(89.0);
		newAliceGrades.add(81.0);
		newAliceGrades.add(92.0);
		system.updateGrades(1, newAliceGrades);

		System.out.println("Alice's average grade: " + system.getAverageGrade(1));
		System.out.println("Bob's average grade: " + system.getAverageGrade(2));
	}
}
