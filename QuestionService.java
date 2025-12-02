package Quiz;
import java.util.*;

public class QuestionService {

    Question[] questions = new Question[5];
    String[] ans = new String[5];

    public QuestionService()
    {
        questions[0] = new Question(1, "Size of int", "2", "4", "6", "8", "4");
        questions[1] = new Question(2, "Which keyword is used to inherit a class?", "extends", "implements", "this", "super", "extends");
        questions[2] = new Question(3, "Default value of boolean?", "true", "false", "0", "null", "false");
        questions[3] = new Question(4, "Which OOP concept hides internal details?", "Abstraction", "Encapsulation", "Polymorphism", "Inheritance", "Encapsulation");
        questions[4] = new Question(5, "Which method is the entry point in Java?", "start()", "run()", "main()", "init()", "main()");

    }

    public void PlayQuiz(){
        int i = 0;
        for(Question q: questions) {
            System.out.println(q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOption1());
            System.out.println(q.getOption2());
            System.out.println(q.getOption3());
            System.out.println(q.getOption4());
            Scanner sc = new Scanner(System.in);
            ans[i++] = sc.nextLine();
        }

        for(String s: ans)
            System.out.println(s);
    }

    public void printScore ()
    {
        int score = 0;
        for(int i=0; i<questions.length; i++)
        {
            Question que = questions [i];
            String actualAnswer = que.getAnswer();
            String userAnswer = ans[i];
            if (actualAnswer.equals(userAnswer))
            {
                score++;
            }
        }
        System.out.println("YOUR SCORE IS: " + score);
    }

}
