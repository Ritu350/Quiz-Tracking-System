package model;

import java.util.List;

public class Question {
    private int id;
    private int quizId;
    private String questionText;
    private String questionType;
    private int points;
    private List<Option> options;
    
    // Constructors, Getters and Setters
    public Question() {}
    
    public Question(int quizId, String questionText, String questionType, int points) {
        this.quizId = quizId;
        this.questionText = questionText;
        this.questionType = questionType;
        this.points = points;
    }
    
    // Getters and Setters...
}

class Option {
    private int id;
    private int questionId;
    private String optionText;
    private boolean isCorrect;
    
    // Constructors, Getters and Setters
    public Option() {}
    
    public Option(int questionId, String optionText, boolean isCorrect) {
        this.questionId = questionId;
        this.optionText = optionText;
        this.isCorrect = isCorrect;
    }
    
    // Getters and Setters...
}