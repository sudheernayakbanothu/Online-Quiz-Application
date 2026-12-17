import java.util.Scanner;

public class Quiz {
    private Student student;
    private Question[] questions;
    private int totalMarks;
    private int obtainedMarks;
    private int correctAnswers;
    private int incorrectAnswers;

    public Quiz(Student student) {
        this.student = student;
        this.questions = createQuestions();
        this.totalMarks = calculateTotalMarks();
        this.obtainedMarks = 0;
        this.correctAnswers = 0;
        this.incorrectAnswers = 0;
    }

    private Question[] createQuestions() {
        Question[] quizQuestions = new Question[10];

        quizQuestions[0] = new Question(
            "Which keyword is used to define a class in Java?",
            new String[]{"struct", "class", "object", "define"},
            2,
            2
        );

        quizQuestions[1] = new Question(
            "What is the default value of an int variable in a Java class?",
            new String[]{"0", "null", "1", "undefined"},
            1,
            2
        );

        quizQuestions[2] = new Question(
            "Which OOP concept binds data and methods together and restricts direct access using private variables?",
            new String[]{"Polymorphism", "Inheritance", "Encapsulation", "Abstraction"},
            3,
            2
        );

        quizQuestions[3] = new Question(
            "Which method is the entry point of a standalone Java console application?",
            new String[]{"start()", "run()", "init()", "main(String[] args)"},
            4,
            2
        );

        quizQuestions[4] = new Question(
            "What is a constructor in Java?",
            new String[]{
                "A method used to destroy objects",
                "A special block used to initialize an object when it is created",
                "A loop statement",
                "A built-in Java package"
            },
            2,
            2
        );

        quizQuestions[5] = new Question(
            "Which class in java.util is commonly used to read input from the console?",
            new String[]{"Reader", "Scanner", "Printer", "Formatter"},
            2,
            2
        );

        quizQuestions[6] = new Question(
            "What is the index of the first element in a Java array?",
            new String[]{"1", "-1", "0", "Depends on the data type"},
            3,
            2
        );

        quizQuestions[7] = new Question(
            "Which keyword is used to create an object (allocate memory) in Java?",
            new String[]{"create", "make", "new", "alloc"},
            3,
            2
        );

        quizQuestions[8] = new Question(
            "Which access modifier makes a variable accessible only within the same class?",
            new String[]{"public", "protected", "default", "private"},
            4,
            2
        );

        quizQuestions[9] = new Question(
            "If an array 'questions' has length 10, what is the index of its last element?",
            new String[]{"10", "9", "11", "8"},
            2,
            2
        );

        return quizQuestions;
    }

    private int calculateTotalMarks() {
        int sum = 0;
        for (int i = 0; i < questions.length; i++) {
            sum += questions[i].getMarks();
        }
        return sum;
    }

    public Result startQuiz(Scanner scanner) {
        obtainedMarks = 0;
        correctAnswers = 0;
        incorrectAnswers = 0;

        System.out.println("\n============================================================");
        System.out.println("                      QUIZ STARTED");
        System.out.println("============================================================");
        student.displayStudentDetails();
        System.out.println("Total Questions : " + questions.length);
        System.out.println("Total Marks     : " + totalMarks);

        for (int i = 0; i < questions.length; i++) {
            Question currentQuestion = questions[i];
            currentQuestion.displayQuestion(i + 1);

            int userAnswer = readValidOption(scanner, currentQuestion.getOptions().length);

            if (currentQuestion.checkAnswer(userAnswer)) {
                System.out.println("Result: Correct! (+" + currentQuestion.getMarks() + " marks)");
                correctAnswers++;
                obtainedMarks += currentQuestion.getMarks();
            } else {
                int correctOpt = currentQuestion.getCorrectOption();
                String correctText = currentQuestion.getOptions()[correctOpt - 1];
                System.out.println("Result: Incorrect! Correct answer is " + correctOpt + ". " + correctText);
                incorrectAnswers++;
            }
        }

        return new Result(
            student,
            questions.length,
            correctAnswers,
            incorrectAnswers,
            totalMarks,
            obtainedMarks
        );
    }

    private int readValidOption(Scanner scanner, int maxOption) {
        while (true) {
            System.out.print("Enter your answer (1-" + maxOption + "): ");
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= maxOption) {
                    return choice;
                }
                System.out.println("Invalid choice. Please enter a number between 1 and " + maxOption + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric option (1-" + maxOption + ").");
            }
        }
    }

    public int getTotalQuestions() {
        return questions.length;
    }

    public int getTotalMarks() {
        return totalMarks;
    }

    public int getObtainedMarks() {
        return obtainedMarks;
    }
}
