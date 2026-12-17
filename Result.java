public class Result {
    private static final double PASS_PERCENTAGE = 40.0;

    private Student student;
    private int totalQuestions;
    private int correctAnswers;
    private int incorrectAnswers;
    private int totalMarks;
    private int obtainedMarks;

    public Result(Student student, int totalQuestions, int correctAnswers,
                  int incorrectAnswers, int totalMarks, int obtainedMarks) {
        this.student = student;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.incorrectAnswers = incorrectAnswers;
        this.totalMarks = totalMarks;
        this.obtainedMarks = obtainedMarks;
    }

    public double calculatePercentage() {
        if (totalMarks == 0) {
            return 0.0;
        }
        return ((double) obtainedMarks / totalMarks) * 100.0;
    }

    public boolean isPassed() {
        return calculatePercentage() >= PASS_PERCENTAGE;
    }

    public void displayResult() {
        double percentage = calculatePercentage();
        String status = isPassed() ? "PASS" : "FAIL";

        System.out.println("\n============================================================");
        System.out.println("                        QUIZ RESULT");
        System.out.println("============================================================");
        student.displayStudentDetails();
        System.out.println("------------------------------------------------------------");
        System.out.println("Total Questions   : " + totalQuestions);
        System.out.println("Correct Answers   : " + correctAnswers);
        System.out.println("Incorrect Answers : " + incorrectAnswers);
        System.out.println("Obtained Marks    : " + obtainedMarks + " / " + totalMarks);
        System.out.printf("Percentage        : %.2f%%%n", percentage);
        System.out.println("Status            : " + status + " (Passing Requirement: " + PASS_PERCENTAGE + "%)");
        System.out.println("============================================================");
    }
}
