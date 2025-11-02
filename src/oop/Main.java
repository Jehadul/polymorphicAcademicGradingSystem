package oop;

import java.util.*;

public class Main {
	public static void main(String[] args) {

		Student u1 = new UndergraduateStudent("Alice Rahman", "U101", "CSE", 75, 80, 78);
		Student g1 = new GraduateStudent("Rahim Karim", "G302", "EEE", 92, 85, 88);
		Student p1 = new PhDStudent("Dr. Nabila Amin", "P501", "CSE", 96, 90);
		Student m1 = new ExchangeStudent("Jehadul Hoque", "E601", "MIT", 82, 78, 84);

		List<Student> students = Arrays.asList(u1, g1, p1, m1);

		Course course = new Course("CSE 505", "Advanced Programming Paradigms", students);
		course.printGradeReport();
	}
}
