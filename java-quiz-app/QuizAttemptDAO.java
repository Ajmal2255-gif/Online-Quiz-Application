import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizAttemptDAO {
    
    public int saveQuizAttempt(QuizAttempt attempt) {
        String sql = "INSERT INTO quiz_attempts (user_id, quiz_id, score, total_questions, time_taken) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, attempt.getUserId());
            pstmt.setInt(2, attempt.getQuizId());
            pstmt.setInt(3, attempt.getScore());
            pstmt.setInt(4, attempt.getTotalQuestions());
            pstmt.setInt(5, attempt.getTimeTaken());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                ResultSet generatedKeys = pstmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error saving quiz attempt: " + e.getMessage());
        }
        return -1;
    }
    
    public boolean saveUserResponse(int attemptId, int questionId, char selectedAnswer, boolean isCorrect) {
        String sql = "INSERT INTO user_responses (attempt_id, question_id, selected_answer, is_correct) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, attemptId);
            pstmt.setInt(2, questionId);
            pstmt.setString(3, String.valueOf(selectedAnswer));
            pstmt.setBoolean(4, isCorrect);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error saving user response: " + e.getMessage());
            return false;
        }
    }
    
    public List<QuizAttempt> getUserAttempts(int userId) {
        List<QuizAttempt> attempts = new ArrayList<>();
        String sql = "SELECT qa.*, q.title as quiz_title FROM quiz_attempts qa " +
                    "JOIN quizzes q ON qa.quiz_id = q.id WHERE qa.user_id = ? ORDER BY qa.attempt_date DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                QuizAttempt attempt = new QuizAttempt();
                attempt.setId(rs.getInt("id"));
                attempt.setUserId(rs.getInt("user_id"));
                attempt.setQuizId(rs.getInt("quiz_id"));
                attempt.setScore(rs.getInt("score"));
                attempt.setTotalQuestions(rs.getInt("total_questions"));
                attempt.setTimeTaken(rs.getInt("time_taken"));
                attempt.setAttemptDate(rs.getTimestamp("attempt_date"));
                attempts.add(attempt);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching user attempts: " + e.getMessage());
        }
        return attempts;
    }
    
    public List<QuizAttempt> getAllAttempts() {
        List<QuizAttempt> attempts = new ArrayList<>();
        String sql = "SELECT qa.*, u.username, q.title as quiz_title FROM quiz_attempts qa " +
                    "JOIN users u ON qa.user_id = u.id " +
                    "JOIN quizzes q ON qa.quiz_id = q.id ORDER BY qa.attempt_date DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                QuizAttempt attempt = new QuizAttempt();
                attempt.setId(rs.getInt("id"));
                attempt.setUserId(rs.getInt("user_id"));
                attempt.setQuizId(rs.getInt("quiz_id"));
                attempt.setScore(rs.getInt("score"));
                attempt.setTotalQuestions(rs.getInt("total_questions"));
                attempt.setTimeTaken(rs.getInt("time_taken"));
                attempt.setAttemptDate(rs.getTimestamp("attempt_date"));
                attempts.add(attempt);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all attempts: " + e.getMessage());
        }
        return attempts;
    }
}
