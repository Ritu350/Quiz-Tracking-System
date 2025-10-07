package service;

import dao.QuizDAO;
import model.Quiz;
import model.Question;
import model.Option;

import java.util.List;

public class QuizService {
    private QuizDAO quizDAO;
    
    public QuizService() {
        this.quizDAO = new QuizDAO();
    }
    
    public List<Quiz> getAllQuizzes() {
        return quizDAO.getAllQuizzes();
    }
    
    public Quiz getQuizWithQuestions(int quizId) {
        return quizDAO.getQuizWithQuestions(quizId);
    }
    
    public int calculateScore(Quiz quiz, List<Integer> selectedOptions) {
        int score = 0;
        // Implementation for calculating score based on selected options
        return score;
    }
}