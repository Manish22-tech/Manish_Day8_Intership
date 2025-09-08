package QuizApp;

import java.util.*;

public class Question {
    String questionText;
    List<String>options;
    int correctOption;
    Question(String questionText, List<String>options, int correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    public boolean askQuestion(Scanner sc){
        System.out.println("\n"+questionText);
        for(int i=0;i<options.size();i++){
            System.out.println((i+1)+" ."+options.get(i));
        }
        System.out.print("Enter your answer1-"+options.size()+"): ");
        int answer=sc.nextInt();
        return answer==correctOption;


    }


}
