import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("============================================================");
        System.out.println("     WELCOME TO ONLINE QUIZ APPLICATION (JAVA OOPs)");
        System.out.println("============================================================");

        while (running) {
            displayMenu();
            int choice = readMenuChoice(scanner);

            switch (choice) {
                case 1:
                    startQuizFlow(scanner);
                    break;
                case 2:
                    viewInstructions();
                    break;
                case 3:
                    aboutProject();
                    break;
                case 4:
                    System.out.println("\nThank you for using the Online Quiz Application. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid option. Please select a number between 1 and 4.");
                    break;
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n------------------------ MAIN MENU -------------------------");
        System.out.println("1. Start Quiz");
        System.out.println("2. View Instructions");
        System.out.println("3. About Project");
        System.out.println("4. Exit");
        System.out.println("------------------------------------------------------------");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            System.out.print("Enter your choice (1-4): ");
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 4) {
                    return choice;
                }
                System.out.println("Please enter a valid option between 1 and 4.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
            }
        }
    }

    private static void startQuizFlow(Scanner scanner) {
        System.out.println("\n------------------- STUDENT DETAILS ------------------------");
        String name = readNonEmptyString(scanner, "Enter Student Name        : ");
        String rollNumber = readNonEmptyString(scanner, "Enter Student Roll Number : ");

        Student student = new Student(name, rollNumber);
        Quiz quiz = new Quiz(student);
        Result result = quiz.startQuiz(scanner);
        result.displayResult();
    }

    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    private static void viewInstructions() {
        System.out.println("\n============================================================");
        System.out.println("                     QUIZ INSTRUCTIONS");
        System.out.println("============================================================");
        System.out.println("1. Enter your Name and Roll Number before starting the quiz.");
        System.out.println("2. The quiz contains 10 multiple-choice questions.");
        System.out.println("3. Each question carries 2 marks (Total Marks: 20).");
        System.out.println("4. For each question, enter the option number (1, 2, 3, or 4).");
        System.out.println("5. There is no negative marking for incorrect answers.");
        System.out.println("6. A minimum of 40.00% is required to pass the quiz.");
        System.out.println("============================================================");
    }

    private static void aboutProject() {
        System.out.println("\n============================================================");
        System.out.println("                       ABOUT PROJECT");
        System.out.println("============================================================");
        System.out.println("Project Title : Online Quiz Application Using Java OOPs");
        System.out.println("Language      : Core Java (Console-Based Application)");
        System.out.println("Architecture  : 5 Modular Classes");
        System.out.println("                - Main.java     (Menu & Application Flow)");
        System.out.println("                - Student.java  (Student Information)");
        System.out.println("                - Question.java (Question & Answer Logic)");
        System.out.println("                - Quiz.java     (Quiz Execution & Scoring)");
        System.out.println("                - Result.java   (Percentage & Pass/Fail)");
        System.out.println("OOPs Concepts : Classes & Objects, Encapsulation,");
        System.out.println("                Constructors, Arrays of Objects,");
        System.out.println("                and Object Interaction.");
        System.out.println("============================================================");
    }
}
