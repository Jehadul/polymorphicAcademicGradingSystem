package oop;

class PhDStudent extends Student {
	private double publicationScore;
	private double defenseScore;

	public PhDStudent(String name, String studentId, String department, double publicationScore, double defenseScore) {
		super(name, studentId, department);
		this.publicationScore = publicationScore;
		this.defenseScore = defenseScore;
	}

	@Override
	public double calculateFinalGrade() {
		double finalGrade = publicationScore * 0.7 + defenseScore * 0.3;

		if (publicationScore >= 95) {
			finalGrade += 5;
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
