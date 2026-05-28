
public class Question {
   private String type;
   private String questionText;
   private String options[];
   private String correctAnswer;


    //Constructor
    public Question(String type, String questionText, String[] options, String correctAnswer){
        this.type = type;
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    //Getters
    public String getType() {
        return type;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    // Display the questions()
    public void displayQuestion() {
        System.out.println(questionText);
        if(type.equalsIgnoreCase("TF")){
            System.out.println("True/False");
        }else {
            char label ='a';
            for (String option : options) {
                System.out.println(label + ") " + option);
                label++;
            }
        }
    }
}