//QuizInterface.java class
//Author: WILLIAM TAN JUN KHAI (106704)
//Date Created : 28/5/2026
//Description: Interface for logic of quiz to be implemented by Quiz class.

public interface QuizInt {
    void loadQuestions(String filename); 
    void shuffleQuestions();              
    double calculateScore();               
}

