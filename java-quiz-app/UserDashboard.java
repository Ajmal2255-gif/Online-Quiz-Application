import java.util.List;
import java.util.Scanner;

public class UserDashboard {
    private Scanner scanner;
    private QuizDAO quizDAO;
    private QuizAttemptDAO attemptDAO;
    private QuizEngine quizEngine;
    
    public UserDashboard() {
        this.scanner = new Scanner(System.in);
        this.quizDAO = new QuizDAO();
        this.attemptDAO = new QuizAttemptDAO();
        this.quizEngine = new QuizEngine();
    }
    
    public void showUserMenu(User user) {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("🎓 USER DASHBOARD - Welcome " + user.getUsername());
            System.out.println("=".repeat(50));
            System.out.println("1. 🎯 Take Quiz");
            System.out.println("2. 📊 View My Results");
            System.out.println("3. 📋 Available Quizzes");
            System.out.println("4. 🚪 Logout");
            System.out.print("\nSelect an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    takeQuiz(user);
                    break;
                case 2:
                    viewMyResults(user);
                    break;
                case 3:
                    viewAvailableQuizzes();
                    break;
                case 4:
                    System.out.println("👋 Logging out...");
                    return;
                default:
                    System.out.println("❌ Invalid option! Please try again.");
            }
        }
    }
    
    private void takeQuiz(User user) {
        List<Quiz> quizzes = quizDAO.getAllQuizzes();
        
        if (quizzes.isEmpty()) {
            System.out.println("📭 No quizzes available at the moment!");
            return;
        }
        
        System.out.println("\n🎯 AVAILABLE QUIZZES");
        System.out.println("=".repeat(50));
        
        for (int i = 0; i < quizzes.size(); i++) {
            Quiz quiz = quizzes.get(i);
            System.out.println((i + 1) + ". " + quiz.getTitle());
            System.out.println("   📝 " + quiz.getDescription());
            System.out.println("   ⏱️  Time Limit: " + quiz.getTimeLimit() + " minutes");
            System.out.println("   ❓ Questions: " + quiz.getTotalQuestions());
            System.out.println("   " + "─".repeat(40));
        }
        
        System.out.print("\nSelect a quiz (1-" + quizzes.size() + ") or 0 to go back: ");
        int choice = getIntInput();
        
        if (choice == 0) {
            return;
        }
        
        if (choice < 1 || choice > quizzes.size()) {
            System.out.println("❌ Invalid selection!");
            return;
        }
        
        Quiz selectedQuiz = quizzes.get(choice - 1);
        
        System.out.println("\n📋 Quiz Selected: " + selectedQuiz.getTitle());
        System.out.println("📝 Description: " + selectedQuiz.getDescription());
        System.out.println("⏱️  Time Limit: " + selectedQuiz.getTimeLimit() + " minutes");
        System.out.println("❓ Total Questions: " + selectedQuiz.getTotalQuestions());
        
        System.out.print("\nDo you want to start this quiz? (y/n): ");
        scanner.nextLine(); // Clear buffer
        String confirm = scanner.nextLine().toLowerCase();
        
        if (confirm.equals("y") || confirm.equals("yes")) {
            quizEngine.conductQuiz(user, selectedQuiz);
        } else {
            System.out.println("Quiz cancelled.");
        }
    }
    
    private void viewMyResults(User user) {
        List<QuizAttempt> attempts = attemptDAO.getUserAttempts(user.getId());
        
        if (attempts.isEmpty()) {
            System.out.println("📭 You haven't taken any quizzes yet!");
            return;
        }
        
        System.out.println("\n📊 YOUR QUIZ HISTORY");
        System.out.println("=".repeat(70));
        
        double totalPercentage = 0;
        int totalAttempts = attempts.size();
        
        for (QuizAttempt attempt : attempts) {
            System.out.println("📅 Date: " + attempt.getAttemptDate());
            System.out.println("🎯 Quiz ID: " + attempt.getQuizId());
            System.out.println("📊 Score: " + attempt.getScore() + "/" + attempt.getTotalQuestions());
            System.out.println("📈 Percentage: " + String.format("%.2f", attempt.getPercentage()) + "%");
            System.out.println("⏱️  Time Taken: " + formatTime(attempt.getTimeTaken()));
            
            // Performance indicator
            double percentage = attempt.getPercentage();
            if (percentage >= 80) {
                System.out.println("🏆 Performance: Excellent");
            } else if (percentage >= 60) {
                System.out.println("👍 Performance: Good");
            } else if (percentage >= 40) {
                System.out.println("📚 Performance: Average");
            } else {
                System.out.println("💪 Performance: Needs Improvement");
            }
            
            totalPercentage += percentage;
            System.out.println("─".repeat(70));
        }
        
        // Show overall statistics
        double averagePercentage = totalPercentage / totalAttempts;
        System.out.println("\n📈 OVERALL STATISTICS");
        System.out.println("Total Quizzes Taken: " + totalAttempts);
        System.out.println("Average Score: " + String.format("%.2f", averagePercentage) + "%");
        
        if (averagePercentage >= 80) {
            System.out.println("🏆 Overall Performance: Excellent! Keep it up!");
        } else if (averagePercentage >= 60) {
            System.out.println("👍 Overall Performance: Good! You're doing well!");
        } else if (averagePercentage >= 40) {
            System.out.println("📚 Overall Performance: Average. There's room for improvement!");
        } else {
            System.out.println("💪 Overall Performance: Keep practicing! You'll improve!");
        }
        
        System.out.println("=".repeat(70));
    }
    
    private void viewAvailableQuizzes() {
        List<Quiz> quizzes = quizDAO.getAllQuizzes();
        
        if (quizzes.isEmpty()) {
            System.out.println("📭 No quizzes available at the moment!");
            return;
        }
        
        System.out.println("\n📋 AVAILABLE QUIZZES");
        System.out.println("=".repeat(50));
        
        for (Quiz quiz : quizzes) {
            System.out.println("🎯 " + quiz.getTitle());
            System.out.println("   📝 " + quiz.getDescription());
            System.out.println("   ⏱️  Time Limit: " + quiz.getTimeLimit() + " minutes");
            System.out.println("   ❓ Questions: " + quiz.getTotalQuestions());
            System.out.println("   " + "─".repeat(40));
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
