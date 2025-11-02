package oop;

class UndergraduateStudent extends Student {
	private double assignmentScore;
	private double midtermScore;
	private double finalExamScore;

	public UndergraduateStudent(String name, String studentId, String department, double assignmentScore,
			double midtermScore, double finalExamScore) {
		super(name, studentId, department);
		this.assignmentScore = assignmentScore;
		this.midtermScore = midtermScore;
		this.finalExamScore = finalExamScore;
	}

	@Override
	public double calculateFinalGrade() {
		double finalGrade = assignmentScore * 0.3 + midtermScore * 0.3 + finalExamScore * 0.4;

		if (department.equalsIgnoreCase("CSE")) {
			finalGrade *= 1.02; // 2% bonus
		}

		return Math.min(finalGrade, 100);
	}

	@Override
	public String getGradeLetter() {
		double g = calculateFinalGrade();
		if (g >= 90)
			return "A+";
		else if (g >= 80)
			return "A";
		else if (g >= 70)
			return "B";
		else if (g >= 60)
			return "C";
		else
			return "F";
	}
}
