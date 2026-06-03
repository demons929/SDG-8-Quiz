// Question class
// Author: William Tan Jun Khai (106704)
// Date Created : 29/5/2026
// Description: Parent class for different types of questions

public abstract class Question {
    //Attributes
    protected String questionText;   
    protected String[] options;      
    protected String correctAnswer;  // Single correct answer (MSQ overrides differently)

    //Constructor
    public Question(String questionText, String[] options, String correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    //Methods
    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    //Abstract method: subclasses must override
    public abstract boolean checkAnswer(String userAnswer);
}

// For each class must have get and set method for each attribute.
// Must have but not compulsory use for it.