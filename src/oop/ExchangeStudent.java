package oop;

class ExchangeStudent extends UndergraduateStudent {
	private double gpa;

	public ExchangeStudent(String name, String studentId, String department, double assignmentScore,
			double midtermScore, double finalExamScore) {
		super(name, studentId, department, assignmentScore, midtermScore, finalExamScore);
	}

	@Override
	public double calculateFinalGrade() {
		double grade100 = super.calculateFinalGrade();
		gpa = grade100 / 25.0 * 1.0;
		return Math.min(gpa, 4.0);
	}

	@Override
	public String getGradeLetter() {
		double g = calculateFinalGrade();
		if (g >= 3.7)
			return "A";
		else if (g >= 3.0)
			return "B";
		else if (g >= 2.0)
			return "C";
		else if (g >= 1.0)
			return "D";
		else
			return "F";
	}

	@Override
	public boolean isPassed() {
		return calculateFinalGrade() >= 2.0;
	}
}
