import java.util.List;
import java.util.Scanner;

public class AdminPanel {
    private Scanner scanner;
    private QuestionDAO questionDAO;
    private QuizDAO quizDAO;
    private UserDAO userDAO;
    private QuizAttemptDAO attemptDAO;
    
    public AdminPanel() {
        this.scanner = new Scanner(System.in);
        this.questionDAO = new QuestionDAO();
        this.quizDAO = new QuizDAO();
        this.userDAO = new UserDAO();
        this.attemptDAO = new QuizAttemptDAO();
    }
    
    public void showAdminMenu(User admin) {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("🔧 ADMIN PANEL - Welcome " + admin.getUsername());
            System.out.println("=".repeat(50));
            System.out.println("1. 📝 Manage Questions");
            System.out.println("2. 🎯 Manage Quizzes");
            System.out.println("3. 👥 Manage Users");
            System.out.println("4. 📊 View All Quiz Attempts");
            System.out.println("5. 🚪 Logout");
            System.out.print("\nSelect an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    manageQuestions();
                    break;
                case 2:
                    manageQuizzes(admin);
                    break;
                case 3:
                    manageUsers();
                    break;
                case 4:
                    viewAllAttempts();
                    break;
                case 5:
                    System.out.println("👋 Logging out...");
                    return;
                default:
                    System.out.println("❌ Invalid option! Please try again.");
            }
        }
    }
    
    private void manageQuestions() {
        while (true) {
            System.out.println("\n" + "─".repeat(40));
            System.out.println("📝 QUESTION MANAGEMENT");
            System.out.println("─".repeat(40));
            System.out.println("1. ➕ Add Question");
            System.out.println("2. 📋 View All Questions");
            System.out.println("3. ✏️  Edit Question");
            System.out.println("4. 🗑️  Delete Question");
            System.out.println("5. ⬅️  Back to Admin Menu");
            System.out.print("\nSelect an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addQuestion();
                    break;
                case 2:
                    viewAllQuestions();
                    break;
                case 3:
                    editQuestion();
                    break;
                case 4:
                    deleteQuestion();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("❌ Invalid option! Please try again.");
            }
        }
    }
    
    private void addQuestion() {
        System.out.println("\n➕ ADD NEW QUESTION");
        System.out.println("─".repeat(30));
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Question text: ");
        String questionText = scanner.nextLine();
        
        System.out.print("Option A: ");
        String optionA = scanner.nextLine();
        
        System.out.print("Option B: ");
        String optionB = scanner.nextLine();
        
        System.out.print("Option C: ");
        String optionC = scanner.nextLine();
        
        System.out.print("Option D: ");
        String optionD = scanner.nextLine();
        
        System.out.print("Correct Answer (A/B/C/D): ");
        char correctAnswer = scanner.nextLine().toUpperCase().charAt(0);
        
        System.out.print("Category: ");
        String category = scanner.nextLine();
        
        System.out.print("Difficulty (EASY/MEDIUM/HARD): ");
        String difficulty = scanner.nextLine().toUpperCase();
        
        Question question = new Question(questionText, optionA, optionB, optionC, optionD, 
                                       correctAnswer, category, difficulty);
        
        if (questionDAO.addQuestion(question)) {
            System.out.println("✅ Question added successfully!");
        } else {
            System.out.println("❌ Failed to add question!");
        }
    }
    
    private void viewAllQuestions() {
        List<Question> questions = questionDAO.getAllQuestions();
        
        if (questions.isEmpty()) {
            System.out.println("📭 No questions found!");
            return;
        }
        
        System.out.println("\n📋 ALL QUESTIONS");
        System.out.println("=".repeat(60));
        
        for (Question question : questions) {
            System.out.println("ID: " + question.getId());
            System.out.println("Question: " + question.getQuestionText());
            System.out.println("A) " + question.getOptionA());
            System.out.println("B) " + question.getOptionB());
            System.out.println("C) " + question.getOptionC());
            System.out.println("D) " + question.getOptionD());
            System.out.println("Correct Answer: " + question.getCorrectAnswer());
            System.out.println("Category: " + question.getCategory());
            System.out.println("Difficulty: " + question.getDifficulty());
            System.out.println("─".repeat(60));
        }
    }
    
    private void editQuestion() {
        System.out.print("\n✏️  Enter Question ID to edit: ");
        int questionId = getIntInput();
        
        Question question = questionDAO.getQuestionById(questionId);
        if (question == null) {
            System.out.println("❌ Question not found!");
            return;
        }
        
        System.out.println("\nCurrent Question Details:");
        System.out.println("Question: " + question.getQuestionText());
        System.out.println("A) " + question.getOptionA());
        System.out.println("B) " + question.getOptionB());
        System.out.println("C) " + question.getOptionC());
        System.out.println("D) " + question.getOptionD());
        System.out.println("Correct Answer: " + question.getCorrectAnswer());
        
        scanner.nextLine(); // Clear buffer
        System.out.print("\nNew question text (press Enter to keep current): ");
        String newQuestionText = scanner.nextLine();
        if (!newQuestionText.trim().isEmpty()) {
            question.setQuestionText(newQuestionText);
        }
        
        System.out.print("New Option A (press Enter to keep current): ");
        String newOptionA = scanner.nextLine();
        if (!newOptionA.trim().isEmpty()) {
            question.setOptionA(newOptionA);
        }
        
        System.out.print("New Option B (press Enter to keep current): ");
        String newOptionB = scanner.nextLine();
        if (!newOptionB.trim().isEmpty()) {
            question.setOptionB(newOptionB);
        }
        
        System.out.print("New Option C (press Enter to keep current): ");
        String newOptionC = scanner.nextLine();
        if (!newOptionC.trim().isEmpty()) {
            question.setOptionC(newOptionC);
        }
        
        System.out.print("New Option D (press Enter to keep current): ");
        String newOptionD = scanner.nextLine();
        if (!newOptionD.trim().isEmpty()) {
            question.setOptionD(newOptionD);
        }
        
        System.out.print("New Correct Answer (A/B/C/D, press Enter to keep current): ");
        String newCorrectAnswer = scanner.nextLine().toUpperCase();
        if (!newCorrectAnswer.trim().isEmpty()) {
            question.setCorrectAnswer(newCorrectAnswer.charAt(0));
        }
        
        if (questionDAO.updateQuestion(question)) {
            System.out.println("✅ Question updated successfully!");
        } else {
            System.out.println("❌ Failed to update question!");
        }
    }
    
    private void deleteQuestion() {
        System.out.print("\n🗑️  Enter Question ID to delete: ");
        int questionId = getIntInput();
        
        if (questionDAO.deleteQuestion(questionId)) {
            System.out.println("✅ Question deleted successfully!");
        } else {
            System.out.println("❌ Failed to delete question!");
        }
    }
    
    private void manageQuizzes(User admin) {
        while (true) {
            System.out.println("\n" + "─".repeat(40));
            System.out.println("🎯 QUIZ MANAGEMENT");
            System.out.println("─".repeat(40));
            System.out.println("1. ➕ Create Quiz");
            System.out.println("2. 📋 View All Quizzes");
            System.out.println("3. ✏️  Edit Quiz");
            System.out.println("4. 🗑️  Delete Quiz");
            System.out.println("5. ⬅️  Back to Admin Menu");
            System.out.print("\nSelect an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    createQuiz(admin);
                    break;
                case 2:
                    viewAllQuizzes();
                    break;
                case 3:
                    editQuiz();
                    break;
                case 4:
                    deleteQuiz();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("❌ Invalid option! Please try again.");
            }
        }
    }
    
    private void createQuiz(User admin) {
        System.out.println("\n➕ CREATE NEW QUIZ");
        System.out.println("─".repeat(30));
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Quiz title: ");
        String title = scanner.nextLine();
        
        System.out.print("Quiz description: ");
        String description = scanner.nextLine();
        
        System.out.print("Time limit (in minutes): ");
        int timeLimit = getIntInput();
        
        System.out.print("Number of questions: ");
        int totalQuestions = getIntInput();
        
        Quiz quiz = new Quiz(title, description, timeLimit, totalQuestions, admin.getId());
        
        if (quizDAO.addQuiz(quiz)) {
            System.out.println("✅ Quiz created successfully!");
        } else {
            System.out.println("❌ Failed to create quiz!");
        }
    }
    
    private void viewAllQuizzes() {
        List<Quiz> quizzes = quizDAO.getAllQuizzes();
        
        if (quizzes.isEmpty()) {
            System.out.println("📭 No quizzes found!");
            return;
        }
        
        System.out.println("\n📋 ALL QUIZZES");
        System.out.println("=".repeat(60));
        
        for (Quiz quiz : quizzes) {
            System.out.println("ID: " + quiz.getId());
            System.out.println("Title: " + quiz.getTitle());
            System.out.println("Description: " + quiz.getDescription());
            System.out.println("Time Limit: " + quiz.getTimeLimit() + " minutes");
            System.out.println("Total Questions: " + quiz.getTotalQuestions());
            System.out.println("─".repeat(60));
        }
    }
    
    private void editQuiz() {
        System.out.print("\n✏️  Enter Quiz ID to edit: ");
        int quizId = getIntInput();
        
        Quiz quiz = quizDAO.getQuizById(quizId);
        if (quiz == null) {
            System.out.println("❌ Quiz not found!");
            return;
        }
        
        System.out.println("\nCurrent Quiz Details:");
        System.out.println("Title: " + quiz.getTitle());
        System.out.println("Description: " + quiz.getDescription());
        System.out.println("Time Limit: " + quiz.getTimeLimit() + " minutes");
        System.out.println("Total Questions: " + quiz.getTotalQuestions());
        
        scanner.nextLine(); // Clear buffer
        System.out.print("\nNew title (press Enter to keep current): ");
        String newTitle = scanner.nextLine();
        if (!newTitle.trim().isEmpty()) {
            quiz.setTitle(newTitle);
        }
        
        System.out.print("New description (press Enter to keep current): ");
        String newDescription = scanner.nextLine();
        if (!newDescription.trim().isEmpty()) {
            quiz.setDescription(newDescription);
        }
        
        System.out.print("New time limit in minutes (0 to keep current): ");
        int newTimeLimit = getIntInput();
        if (newTimeLimit > 0) {
            quiz.setTimeLimit(newTimeLimit);
        }
        
        System.out.print("New total questions (0 to keep current): ");
        int newTotalQuestions = getIntInput();
        if (newTotalQuestions > 0) {
            quiz.setTotalQuestions(newTotalQuestions);
        }
        
        if (quizDAO.updateQuiz(quiz)) {
            System.out.println("✅ Quiz updated successfully!");
        } else {
            System.out.println("❌ Failed to update quiz!");
        }
    }
    
    private void deleteQuiz() {
        System.out.print("\n🗑️  Enter Quiz ID to delete: ");
        int quizId = getIntInput();
        
        if (quizDAO.deleteQuiz(quizId)) {
            System.out.println("✅ Quiz deleted successfully!");
        } else {
            System.out.println("❌ Failed to delete quiz!");
        }
    }
    
    private void manageUsers() {
        while (true) {
            System.out.println("\n" + "─".repeat(40));
            System.out.println("👥 USER MANAGEMENT");
            System.out.println("─".repeat(40));
            System.out.println("1. 📋 View All Users");
            System.out.println("2. 🗑️  Delete User");
            System.out.println("3. ⬅️  Back to Admin Menu");
            System.out.print("\nSelect an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    viewAllUsers();
                    break;
                case 2:
                    deleteUser();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("❌ Invalid option! Please try again.");
            }
        }
    }
    
    private void viewAllUsers() {
        List<User> users = userDAO.getAllUsers();
        
        if (users.isEmpty()) {
            System.out.println("📭 No users found!");
            return;
        }
        
        System.out.println("\n📋 ALL USERS");
        System.out.println("=".repeat(60));
        
        for (User user : users) {
            System.out.println("ID: " + user.getId());
            System.out.println("Username: " + user.getUsername());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Role: " + user.getRole());
            System.out.println("─".repeat(60));
        }
    }
    
    private void deleteUser() {
        System.out.print("\n🗑️  Enter User ID to delete: ");
        int userId = getIntInput();
        
        if (userDAO.deleteUser(userId)) {
            System.out.println("✅ User deleted successfully!");
        } else {
            System.out.println("❌ Failed to delete user!");
        }
    }
    
    private void viewAllAttempts() {
        List<QuizAttempt> attempts = attemptDAO.getAllAttempts();
        
        if (attempts.isEmpty()) {
            System.out.println("📭 No quiz attempts found!");
            return;
        }
        
        System.out.println("\n📊 ALL QUIZ ATTEMPTS");
        System.out.println("=".repeat(80));
        
        for (QuizAttempt attempt : attempts) {
            System.out.println("Attempt ID: " + attempt.getId());
            System.out.println("User ID: " + attempt.getUserId());
            System.out.println("Quiz ID: " + attempt.getQuizId());
            System.out.println("Score: " + attempt.getScore() + "/" + attempt.getTotalQuestions() + 
                             " (" + String.format("%.2f", attempt.getPercentage()) + "%)");
            System.out.println("Time Taken: " + formatTime(attempt.getTimeTaken()));
            System.out.println("Date: " + attempt.getAttemptDate());
            System.out.println("─".repeat(80));
        }
    }
    
    private String formatTime(int seconds) {
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;
        return String.format("%d:%02d", minutes, remainingSeconds);
    }
    
    private int getIntInput() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }
}
