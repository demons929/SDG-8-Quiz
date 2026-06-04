//QuizInterface.java class
//Author: WILLIAM TAN JUN KHAI (106704)
//Date Created : 31/5/2026
//Description: Interface for logic of quiz, to be implemented by Quiz class.

public interface QuizInt {
    void loadQuestions(String filename);   // load questions from file or database
    void shuffleQuestions();               // randomize order of questions
    double calculateScore();               // compute score based on answers
}

