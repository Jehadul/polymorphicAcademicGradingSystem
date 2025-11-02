package oop;

class GraduateStudent extends Student {
	private double projectScore;
	private double examScore;
	private double participationScore;

	public GraduateStudent(String name, String studentId, String department, double projectScore, double examScore,
			double participationScore) {
		super(name, studentId, department);
		this.projectScore = projectScore;
		this.examScore = examScore;
		this.participationScore = participationScore;
	}

	@Override
	public double calculateFinalGrade() {
		double finalGrade = projectScore * 0.5 + examScore * 0.4 + participationScore * 0.1;

		if (projectScore >= 90) {
			finalGrade *= 1.05;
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
