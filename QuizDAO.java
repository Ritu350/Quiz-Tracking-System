package dao;

import model.Quiz;
import model.Question;
import model.Option;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizDAO {
    
    public List<Quiz> getAllQuizzes() {
        List<Quiz> quizzes = new ArrayList<>();
        String sql = "SELECT * FROM quizzes ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                quizzes.add(mapResultSetToQuiz(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting quizzes: " + e.getMessage());
        }
        
        return quizzes;
    }
    
    public Quiz getQuizWithQuestions(int quizId) {
        String quizSql = "SELECT * FROM quizzes WHERE id = ?";
        Quiz quiz = null;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(quizSql)) {
            
            pstmt.setInt(1, quizId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                quiz = mapResultSetToQuiz(rs);
                quiz.setQuestions(getQuestionsForQuiz(quizId));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting quiz: " + e.getMessage());
        }
        
        return quiz;
    }
    
    private List<Question> getQuestionsForQuiz(int quizId) {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE quiz_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, quizId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Question question = mapResultSetToQuestion(rs);
                question.setOptions(getOptionsForQuestion(question.getId()));
                questions.add(question);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting questions: " + e.getMessage());
        }
        
        return questions;
    }
    
    private List<Option> getOptionsForQuestion(int questionId) {
        List<Option> options = new ArrayList<>();
        String sql = "SELECT * FROM options WHERE question_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, questionId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                options.add(mapResultSetToOption(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting options: " + e.getMessage());
        }
        
        return options;
    }
    
    // Mapping methods
    private Quiz mapResultSetToQuiz(ResultSet rs) throws SQLException {
        Quiz quiz = new Quiz();
        quiz.setId(rs.getInt("id"));
        quiz.setTitle(rs.getString("title"));
        quiz.setDescription(rs.getString("description"));
        quiz.setCategory(rs.getString("category"));
        quiz.setDifficultyLevel(rs.getString("difficulty_level"));
        quiz.setTimeLimit(rs.getInt("time_limit"));
        quiz.setCreatedBy(rs.getInt("created_by"));
        quiz.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return quiz;
    }
    
    private Question mapResultSetToQuestion(ResultSet rs) throws SQLException {
        Question question = new Question();
        question.setId(rs.getInt("id"));
        question.setQuizId(rs.getInt("quiz_id"));
        question.setQuestionText(rs.getString("question_text"));
        question.setQuestionType(rs.getString("question_type"));
        question.setPoints(rs.getInt("points"));
        return question;
    }
    
    private Option mapResultSetToOption(ResultSet rs) throws SQLException {
        Option option = new Option();
        option.setId(rs.getInt("id"));
        option.setQuestionId(rs.getInt("question_id"));
        option.setOptionText(rs.getString("option_text"));
        option.setCorrect(rs.getBoolean("is_correct"));
        return option;
    }
}