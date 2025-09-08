package QuizApp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.List;

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        List<Question>question=new ArrayList<>();
        question.add(new Question("Which keyword is use to inherit a class in java?",
                Arrays.asList("super","this","extends","implements"),3));
        question.add(new Question("Which of the following is not OOP concept in java?",
                Arrays.asList("Encapsulation","Polymorphism","Compilation","Inheritance"),3));
        question.add(new Question("What is the default value of int variable  in java?",
                Arrays.asList("0","null","1","undefined"),1));
        question.add(new Question("Which method is the entry point of a java program ?",
                Arrays.asList("start()","main()","run()","init()"),2));
        question.add(new Question("Which collection class does not allow duplicates in java?",
                Arrays.asList("List","Set","Map","Queue"),2));


        int score=0;
        System.out.println("===== Welcome to Java Quiz App =====");
        for(Question q:question){
            if(q.askQuestion(sc)){
                System.out.println("Correct!");
                score++;
            }else{
                System.out.println("X Wrong!");
            }

        }

        System.out.println("\n===== Quiz Over =====");
        System.out.println("Your Score:"+score+"/"+question.size());

        sc.close();


    }
}
