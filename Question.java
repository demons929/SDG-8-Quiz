// Question class
// Author: William Tan Jun Khai (106704)
// Date Created : 27/5/2026
// Description: Parent class for different types of questions

// Abstract class to represent a generic question. (Abstraction)
public abstract class Question {
    //Attributes
    protected String questionText;   
    protected String[] options;       
    protected String correctAnswer; 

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
