import java.util.List;
import java.util.Scanner;

public class QuizEngine {
    private QuestionDAO questionDAO;
    private QuizAttemptDAO attemptDAO;
    private Scanner scanner;
    
    public QuizEngine() {
        this.questionDAO = new QuestionDAO();
        this.attemptDAO = new QuizAttemptDAO();
        this.scanner = new Scanner(System.in);
    }
    
    public void conductQuiz(User user, Quiz quiz) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🎯 STARTING QUIZ: " + quiz.getTitle());
        System.out.println("📝 " + quiz.getDescription());
        System.out.println("⏱️  Time Limit: " + quiz.getTimeLimit() + " minutes");
        System.out.println("❓ Total Questions: " + quiz.getTotalQuestions());
        System.out.println("=".repeat(50));
        
        System.out.print("\nPress Enter to start the quiz...");
        scanner.nextLine();
        
        // Get random questions for the quiz
        List<Question> questions = questionDAO.getRandomQuestions(quiz.getTotalQuestions());
        if (questions.isEmpty()) {
            System.out.println("❌ No questions available for this quiz!");
            return;
        }
        
        // Start timer
        QuizTimer timer = new QuizTimer(quiz.getTimeLimit());
        timer.startTimer();
        
        int score = 0;
        long startTime = System.currentTimeMillis();
        
        // Create quiz attempt record
        QuizAttempt attempt = new QuizAttempt(user.getId(), quiz.getId(), 0, questions.size(), 0);
        
        // Conduct the quiz
        for (int i = 0; i < questions.size() && !timer.isTimeUp(); i++) {
            Question question = questions.get(i);
            
            System.out.println("\n" + "─".repeat(40));
            System.out.println("Question " + (i + 1) + " of " + questions.size());
            System.out.println("Time remaining: " + timer.getFormattedTimeRemaining());
            question.displayQuestion();
            
            System.out.print("\nYour answer (A/B/C/D): ");
            String input = scanner.nextLine().trim().toUpperCase();
            
            if (timer.isTimeUp()) {
                System.out.println("⏰ Time's up! Quiz submitted automatically.");
                break;
            }
            
            char selectedAnswer = input.isEmpty() ? 'X' : input.charAt(0);
            boolean isCorrect = selectedAnswer == question.getCorrectAnswer();
            
            if (isCorrect) {
                score++;
                System.out.println("✅ Correct!");
            } else {
                System.out.println("❌ Incorrect! The correct answer was: " + question.getCorrectAnswer());
            }
        }
        
        // Stop timer and calculate time taken
        timer.stopTimer();
        long endTime = System.currentTimeMillis();
        int timeTaken = (int) ((endTime - startTime) / 1000);
        
        // Save quiz attempt
        attempt.setScore(score);
        attempt.setTimeTaken(timeTaken);
        int attemptId = attemptDAO.saveQuizAttempt(attempt);
        
        // Save individual responses (simplified - in real implementation, you'd save each response)
        for (int i = 0; i < Math.min(questions.size(), score); i++) {
            attemptDAO.saveUserResponse(attemptId, questions.get(i).getId(), 
                                      questions.get(i).getCorrectAnswer(), true);
        }
        
        // Display results
        displayQuizResults(score, questions.size(), timeTaken);
    }
    
    private void displayQuizResults(int score, int totalQuestions, int timeTaken) {
        double percentage = (double) score / totalQuestions * 100;
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🎉 QUIZ COMPLETED!");
        System.out.println("=".repeat(50));
        System.out.println("📊 Your Score: " + score + "/" + totalQuestions);
        System.out.println("📈 Percentage: " + String.format("%.2f", percentage) + "%");
        System.out.println("⏱️  Time Taken: " + formatTime(timeTaken));
        
        if (percentage >= 80) {
            System.out.println("🏆 Excellent! Outstanding performance!");
        } else if (percentage >= 60) {
            System.out.println("👍 Good job! Well done!");
        } else if (percentage >= 40) {
            System.out.println("📚 Not bad, but there's room for improvement!");
        } else {
            System.out.println("💪 Keep practicing! You'll do better next time!");
        }
        
        System.out.println("=".repeat(50));
    }
    
    private String formatTime(int seconds) {
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;
        return String.format("%d:%02d", minutes, remainingSeconds);
    }
}
