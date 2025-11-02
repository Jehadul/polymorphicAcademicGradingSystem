package oop;

import java.util.*;

class Course {
	private String courseCode;
	private String title;
	private List<Student> enrolledStudents;

	public Course(String courseCode, String title, List<Student> enrolledStudents) {
		this.courseCode = courseCode;
		this.title = title;
		this.enrolledStudents = enrolledStudents;
	}

	public void printGradeReport() {
		System.out.println("Course: " + courseCode + " - " + title);
		System.out.println("----------------------------------------------------");
		System.out.println("ID\tName\tType\tFinal Grade\tGrade\tStatus");
		System.out.println("----------------------------------------------------");

		for (Student s : enrolledStudents) {
			double finalGrade = s.calculateFinalGrade();
			String letter = s.getGradeLetter();
			String type = s.getClass().getSimpleName().replace("Student", "");
			String status = s.isPassed() ? "Pass" : "Fail";

			System.out.printf("%s\t%s\t%s\t%.1f\t\t%s\t%s\n", s.studentId, s.name, type, finalGrade, letter, status);
		}
	}

	public double computeClassAverage() {
		double sum = 0;
		for (Student s : enrolledStudents) {
			sum += s.calculateFinalGrade();
		}
		return sum / enrolledStudents.size();
	}
}
